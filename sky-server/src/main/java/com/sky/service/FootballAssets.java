package com.sky.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.net.URI;

/** 数据库保留对象路径。只在读接口中解析地址，本地路径由各端沿用自己的 API 入口。 */
@Component
public class FootballAssets {
    private final String base;

    public FootballAssets(@Value("${cwy.football.asset-base-url:}") String baseUrl) {
        base = baseUrl.trim().replaceFirst("/+$", "");
        if (!base.isEmpty() && !isWebUrl(base)) {
            throw new IllegalArgumentException("请将 cwy.football.asset-base-url 设为完整的 HTTP(S) 地址或留空");
        }
    }

    public String url(String value) {
        if (value == null || value.trim().isEmpty()) return null;
        String key = value.trim();
        if (isWebUrl(key)) return key;
        if (key.startsWith("/")) key = key.substring(1);
        if (!key.matches("football/[a-zA-Z0-9_./-]+") || key.contains("..")) return null;
        return base + "/" + key;
    }

    private boolean isWebUrl(String value) {
        try {
            URI uri = URI.create(value);
            return uri.getHost() != null && ("https".equalsIgnoreCase(uri.getScheme())
                    || "http".equalsIgnoreCase(uri.getScheme()));
        } catch (IllegalArgumentException e) {
            return false;
        }
    }
}
