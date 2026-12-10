package com.comcast.hrm.ListenerImp;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentListImp implements ITestListener{
	
	ExtentReports extent;
	ExtentTest test;
		
	public void onStart(ITestContext context) {
		ExtentSparkReporter spark=new ExtentSparkReporter("./reports/report.html");
		spark.config().setDocumentTitle("Report");
		spark.config().setReportName("Smoke Report");
		spark.config().setTheme(Theme.DARK);
		extent=new ExtentReports();
		extent.attachReporter(spark);
		extent.setSystemInfo("Browser", "Chrome");
		extent.setSystemInfo("Browser version", "Chrome 158");
	}
	public void onTestStart(ITestResult result) {
		test=extent.createTest(result.getMethod().getMethodName());
		UtilityClassObject.setTest(test);
	}
	public void onTestSuccess(ITestResult result) {
		test.log(Status.PASS, "Test pass");
	}
	public void onTestFailure(ITestResult result) {
		String ss="";
		try {
			TakesScreenshot ts=(TakesScreenshot)UtilityClassObject.getDriver();
			ss=ts.getScreenshotAs(OutputType.BASE64);
		}catch(Exception e) {}
		test.log(Status.FAIL, "Test fail");
		test.addScreenCaptureFromBase64String(ss);
	}
	public void onTestSkipped(ITestResult result) {
		test.log(Status.SKIP, "Test skip");
	}
	public void onFinish(ITestContext context) {
		extent.flush();
	}
}
