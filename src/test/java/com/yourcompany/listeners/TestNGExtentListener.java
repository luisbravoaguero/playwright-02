package com.yourcompany.listeners;

import com.aventstack.extentreports.MediaEntityBuilder;
import com.yourcompany.reporting.ExtentReportManager;
import com.yourcompany.reporting.ReportLogger;
import com.yourcompany.utils.ScreenshotUtils;
import org.testng.*;

public class TestNGExtentListener implements ITestListener {

    @Override
    public void onStart(ITestContext context) {
        ExtentReportManager.init();
    }

    @Override
    public void onTestStart(ITestResult result) {
        ExtentReportManager.createTest(result.getMethod().getMethodName());
        ReportLogger.info("Test started");
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        ReportLogger.pass("Test passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        try {
            String base64 = ScreenshotUtils.screenshotBase64();
            ExtentReportManager.test().fail(
                    result.getThrowable(),
                    MediaEntityBuilder.createScreenCaptureFromBase64String(base64).build()
            );
        } catch (Exception e) {
            // If screenshot fails (e.g., page already closed), still record failure
            ReportLogger.fail("Test failed, and screenshot could not be captured: " + e.getMessage());
            ExtentReportManager.test().fail(result.getThrowable());
        }
    }

    @Override
    public void onFinish(ITestContext context) {
        ExtentReportManager.flush();
    }
}
