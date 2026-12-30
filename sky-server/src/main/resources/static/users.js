// 通过 id 找 HTML 元素。所有请求都发到当前页面所在的服务。
const el = id => document.getElementById(id);
// 管理端控制器的公共路径。
const api = '/admin/user';
// 当前搜索条件和分页参数。刷新列表时继续使用已提交的关键词。
const query = {username: '', page: 1, pageSize: 10};
// 当前登录人的编号，只用于页面提示，权限由服务器判断。
let currentId;
// 对话框正在处理的操作和选中行的编号。
let mode, selectedId;
// 新查询开始后，忽略较早返回的旧列表。
let version = 0;

// 显示成功提示或失败原因，不拼接用户提供的 HTML。
function notice(message, failed = false) {
    el('notice').textContent = message;
    el('notice').classList.toggle('failure', failed);
}

// 没有权限时清空表格和管理入口，避免继续显示旧资料。
function lockList() {
    version++;
    el('rows').replaceChildren();
    el('add').hidden = el('list').hidden = true;
    el('access').hidden = false;
    el('editor').close();
}

// 按给定方式访问接口，成功返回 Result.data，失败交给页面显示。
async function request(path, method = 'GET', body) {
    // 沿用登录页的同源会话，不缓存用户资料。
    const options = {method, credentials: 'same-origin', cache: 'no-store'};
    if (body) {
        options.headers = {'Content-Type': 'application/json'};
        options.body = JSON.stringify(body);
    }
    // 等待 HTTP 响应，再读业务结果。
    const response = await fetch(path, options);
    if (response.status === 401 || response.status === 403) lockList();
    const result = await response.json();
    if (!response.ok || result.code !== 1) {
        throw Error(result.msg || '操作失败，请确认后端和 MySQL 已启动');
    }
    return result.data;
}

// 把一条公开资料放进表格，两个按钮都绑定这一行的编号。
function renderRow(user) {
    // 创建新行，账号即使包含特殊符号也只按文字显示。
    const row = el('rows').insertRow();
    row.insertCell().textContent = user.id;
    row.insertCell().textContent = user.username;
    row.insertCell().textContent = user.createTime.replace('T', ' ');
    // 操作列包含修改入口和删除确认入口。
    const actions = row.insertCell();
    const edit = document.createElement('button');
    edit.textContent = '编辑';
    edit.onclick = () => editUser(user.id);
    const remove = document.createElement('button');
    remove.className = 'remove';
    remove.textContent = user.id === currentId ? '当前账号' : '删除';
    remove.disabled = user.id === currentId;
    remove.onclick = () => openEditor('delete', user);
    actions.append(edit, remove);
}

// 读取当前页。删除末页最后一条时，自动回到最后一个有效页。
async function loadPage(message = '') {
    // 记住这次查询的序号。
    const ticket = ++version;
    el('prev').disabled = el('next').disabled = true;
    try {
        // 地址中的三个参数与 UserPageQueryDTO 同名。
        const data = await request(api + '/page?' + new URLSearchParams(query));
        if (ticket !== version) return;
        const pages = Math.max(1, Math.ceil(data.total / query.pageSize));
        if (query.page > pages) {
            query.page = pages;
            return loadPage(message);
        }
        // 清掉上一页，再把 records 中每条记录画成一行。
        el('rows').replaceChildren();
        data.records.forEach(renderRow);
        el('total').textContent = '共 ' + data.total + ' 条';
        el('page').textContent = query.page + ' / ' + pages;
        el('prev').disabled = query.page <= 1;
        el('next').disabled = query.page >= pages;
        el('empty').hidden = data.records.length > 0;
        el('access').hidden = true;
        el('add').hidden = el('list').hidden = false;
        notice(message);
    } catch (error) {
        if (ticket === version || !el('access').hidden) {
            el('rows').replaceChildren();
            notice(error.message, true);
        }
    }
}

// 新增只填账号和密码。编辑只改账号。删除只显示待确认的编号与账号。
function openEditor(action, user = {}) {
    mode = action;
    selectedId = user.id;
    el('editForm').reset();
    el('error').textContent = '';
    el('title').textContent = {add: '新增用户', edit: '编辑用户', delete: '删除用户'}[mode];
    el('nameField').hidden = el('username').disabled = mode === 'delete';
    el('pwdField').hidden = el('password').disabled = mode !== 'add';
    el('username').value = user.username || '';
    el('detail').textContent = mode === 'delete'
        ? '确定删除用户 #' + user.id + '「' + user.username + '」？删除后无法撤销。'
        : mode === 'edit' ? '用户 #' + user.id + '，仅修改账号，保留原密码。' : '为新用户设置本地登录账号。';
    el('save').textContent = mode === 'delete' ? '确认删除' : '保存';
    el('save').className = mode === 'delete' ? 'danger' : 'primary';
    el('editor').showModal();
    if (mode === 'delete') el('cancel').focus();
}

// 点编辑时按编号重新查询，显示服务器返回的最新账号。
async function editUser(id) {
    try {
        const user = await request(api + '/' + id);
        openEditor('edit', user);
    } catch (error) {
        notice(error.message, true);
    }
}

// 用户明确提交表单后，再选择新增、修改或删除。失败保留提示。
el('editForm').onsubmit = async event => {
    event.preventDefault();
    if (el('save').disabled) return;
    el('save').disabled = el('cancel').disabled = true;
    try {
        // 用户名去掉首尾空格，密码保留原值。
        const username = el('username').value.trim();
        if (mode === 'add') {
            await request(api, 'POST', {username, password: el('password').value});
        } else if (mode === 'edit') {
            await request(api, 'PUT', {id: selectedId, username});
        } else if (mode === 'delete') {
            await request(api + '?id=' + selectedId, 'DELETE');
        }
        // 新用户排在最前面，添加成功后清除过滤条件，回到首页。
        if (mode === 'add') {
            query.username = el('keyword').value = '';
            query.page = 1;
        }
        el('editor').close();
        await loadPage({add: '已新增用户', edit: '已保存修改', delete: '已删除用户'}[mode]);
    } catch (error) {
        if (el('editor').open) el('error').textContent = error.message;
        else notice(error.message, true);
    } finally {
        el('save').disabled = el('cancel').disabled = false;
    }
};

// 搜索和重置都从第一页开始。
el('search').onsubmit = event => {
    event.preventDefault();
    query.username = el('keyword').value.trim();
    query.page = 1;
    loadPage();
};
el('search').onreset = () => {
    query.username = '';
    query.page = 1;
    loadPage();
};
// 翻页只改变页码，保留搜索词。
el('prev').onclick = () => { query.page--; loadPage(); };
el('next').onclick = () => { query.page++; loadPage(); };
// 打开、取消和关闭弹窗，关闭后清除输入的密码。
el('add').onclick = () => openEditor('add');
el('cancel').onclick = () => el('editor').close();
el('editor').oncancel = event => { if (el('save').disabled) event.preventDefault(); };
el('editor').onclose = () => { el('password').value = ''; };

// 进入页面或从浏览器历史返回时先读会话，再请求第一页。
window.onpageshow = async () => {
    try {
        const me = await request('/user/user/me');
        currentId = me.id;
        el('identity').textContent = me.username + ' · ID ' + me.id;
        await loadPage();
    } catch (error) {
        lockList();
        el('identity').textContent = '未登录';
        notice(error.message, true);
    }
};
