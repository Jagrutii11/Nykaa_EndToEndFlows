package Listener;

import org.testng.ITestListener;
import org.testng.ITestResult;
/*
public class TestListeners implements ITestListener {

	 public void onTestStart(ITestResult result) {
		    // not implemented
		  }
	 
	 public void onTestSuccess(ITestResult result) {
		    // not implemented
		  }
	 public void onTestFailure(ITestResult result) {
		    // not implemented
		  }
	 
	 public void onTestSkipped(ITestResult result) {
		    // not implemented
		  }	
}*/

import org.testng.ITestContext;



import reports.ExtentManager;
import reports.ExtentTestManager;
import utils.ScreenshotUtils;

import com.aventstack.extentreports.Status;

import TestBase.BaseClass;

public class TestListeners extends BaseClass implements ITestListener {

    @Override
    public void onStart(ITestContext context) {
        ExtentManager.getInstance();
    }

    @Override
    public void onTestStart(ITestResult result) {
        ExtentTestManager.startTest(result.getMethod().getMethodName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        ExtentTestManager.getTest().log(Status.PASS, "Test Passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        String screenshotPath = ScreenshotUtils.captureScreenshot(driver, result.getMethod().getMethodName());
        ExtentTestManager.getTest().log(Status.FAIL, "Test Failed: " + result.getThrowable());
        ExtentTestManager.getTest().addScreenCaptureFromPath(screenshotPath);
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        ExtentTestManager.getTest().log(Status.SKIP, "Test Skipped: " + result.getThrowable());
    }

    @Override
    public void onFinish(ITestContext context) {
        ExtentManager.getInstance().flush();
    }
    
}

