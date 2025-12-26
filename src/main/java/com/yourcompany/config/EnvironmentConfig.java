package com.yourcompany.config;

import com.yourcompany.exceptions.FrameworkException;

public final class EnvironmentConfig {
    private EnvironmentConfig() {}

    public static String getAppUrl() {
        String env = ConfigManager.getEnv();
        String key = "app.url." + env;

        String url = ConfigManager.getGlobal(key);
        if (url == null || url.isBlank()) {
            throw new FrameworkException("Missing app URL for env. Expected key: " + key);
        }
        return url;
    }
}
