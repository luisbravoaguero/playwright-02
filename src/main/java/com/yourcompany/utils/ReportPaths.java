package com.yourcompany.utils;

import com.yourcompany.config.ConfigManager;

import java.nio.file.Path;

public final class ReportPaths {
    private ReportPaths() {}

    public static Path screenshotsDir() {
        String dir = ConfigManager.getGlobal("report.screenshots.dir");
        if (dir == null || dir.isBlank()) dir = "target/screenshots";
        return Path.of(dir);
    }
}
