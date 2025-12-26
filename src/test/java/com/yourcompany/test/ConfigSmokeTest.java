package com.yourcompany.test;

import com.yourcompany.config.ConfigManager;
import com.yourcompany.config.EnvironmentConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.Test;

public class ConfigSmokeTest {
    private static final Logger log = LoggerFactory.getLogger(ConfigSmokeTest.class);

    @Test
    public void shouldLoadConfiguration() {
        ConfigManager.load();

        log.info("LEVEL2_OK browser={}", ConfigManager.getBrowser());
        log.info("LEVEL2_OK headless={}", ConfigManager.isHeadless());
        log.info("LEVEL2_OK timeoutMs={}", ConfigManager.getDefaultTimeoutMs());
        log.info("LEVEL2_OK env={}", ConfigManager.getEnv());
        log.info("LEVEL2_OK appUrl={}", EnvironmentConfig.getAppUrl());
    }
}
