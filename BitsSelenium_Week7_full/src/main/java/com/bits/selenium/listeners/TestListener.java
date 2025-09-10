package com.bits.selenium.listeners;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.bits.selenium.base.BaseTest;
import com.bits.selenium.utils.ScreenshotUtil;
import com.bits.selenium.utils.ConfigReader;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import org.testng.*;

public class TestListener implements ITestListener {

    private static ExtentReports extent = new ExtentReports();
    private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    static {
        ExtentSparkReporter htmlReporter = new ExtentSparkReporter("test-output/extent-report.html");
        extent.attachReporter(htmlReporter);
    }

    @Override
    public void onTestStart(ITestResult result) {
        ExtentTest t = extent.createTest(result.getMethod().getMethodName());
        test.set(t);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        test.get().log(Status.PASS, "Test passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        test.get().log(Status.FAIL, result.getThrowable());
        // try capture screenshot
        try {
            Object instance = result.getInstance();
            // BaseTest has driver field
            String screenshot = ScreenshotUtil.capture(result.getMethod().getMethodName());
            if (!screenshot.isEmpty()) {
                test.get().addScreenCaptureFromPath(screenshot);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        test.get().log(Status.SKIP, "Test skipped");
    }

    @Override
    public void onStart(ITestContext context) { }

    @Override
    public void onFinish(ITestContext context) {
        extent.flush();
    }

    @Override public void onTestFailedButWithinSuccessPercentage(ITestResult result) {}
}
