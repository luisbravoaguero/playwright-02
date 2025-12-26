package com.yourcompany.reporting;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import java.nio.file.Files;
import java.nio.file.Path;

public final class ExtentReportManager {
    private static ExtentReports extent;
    private static final ThreadLocal<ExtentTest> TL_TEST = new ThreadLocal<>();

    private ExtentReportManager() {}

    public static synchronized void init() {
        if (extent != null) return;

        try {
            Path dir = Path.of("target", "extent-reports");
            Files.createDirectories(dir);

            ExtentSparkReporter spark = new ExtentSparkReporter(dir.resolve("extent.html").toString());
            extent = new ExtentReports();
            extent.attachReporter(spark);
        } catch (Exception e) {
            throw new RuntimeException("Failed to initialize ExtentReports", e);
        }
    }

    public static void createTest(String name) {
        TL_TEST.set(extent.createTest(name));
    }

    public static ExtentTest test() {
        return TL_TEST.get();
    }

    public static synchronized void flush() {
        if (extent != null) extent.flush();
    }
}
