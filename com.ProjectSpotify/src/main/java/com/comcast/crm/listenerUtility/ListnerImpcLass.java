package com.comcast.crm.listenerUtility;

import java.io.File;
import java.io.IOException;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.events.EventFiringDecorator;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.comcast.crm.basetest.BaseClass;
import com.crm.generic.webdriverUtility.UtilityClassObject;

public class ListnerImpcLass implements ITestListener, ISuiteListener{
	  public ExtentSparkReporter spark;
	    public  ExtentReports report;
	    public static ExtentTest test;
	public void onStart(ISuite suite) {
		System.out.println("report configuration");
		String time =new Date().toString().replace(" ", "_").replace(":", "_");
		
		ExtentSparkReporter spark =new ExtentSparkReporter("./AdvanceReport/report_"+time+".html");
		spark.config().setDocumentTitle("CRM Test suite Results");
		spark.config().setReportName("CRM report");
		spark.config().setTheme(Theme.DARK);
		
		//add env information and create test
		 report =new ExtentReports();
		report.attachReporter(spark);
		report.setSystemInfo("OS", "Windows-10");
		report.setSystemInfo("BROWSER", "CHROME-100");


	}
	public void onFinish(ISuite suite) {
		System.out.println("report backup");
		report.flush();
	}
	
	public void onTestStart(ITestResult result) {
		System.out.println("====>"+result.getMethod().getMethodName()+"===start===");
		 test =report.createTest(result.getMethod().getMethodName());
		 UtilityClassObject.setTest(test);
		 test.log(Status.INFO, result.getMethod().getMethodName()+"===>STARTED <===");
	}
	
	public void onTestSuccess(ITestResult result) {
		System.out.println("====>"+result.getMethod().getMethodName()+"=====end===");
		test.log(Status.PASS, result.getMethod().getMethodName()+"==> COMPLETED<==");
	}
	
	public void onTestFailure(ITestResult result) {
		String testName =result.getMethod().getMethodName();
		test.log(Status.FAIL, result.getMethod().getMethodName()+"==> FAILED<=="); 
		TakesScreenshot ts = (TakesScreenshot) BaseClass.sdriver;
		//TakesScreenshot ts =(TakesScreenshot) driver;
	       String filePath= ts.getScreenshotAs(OutputType.BASE64);
						
	        // Capture screenshot
	     //   File src = ts.getScreenshotAs(OutputType.FILE);
	       
			String time =new Date().toString().replace(" ", "_").replace(":", "_");
			test.addScreenCaptureFromBase64String(filePath, testName+"_"+time);
           
			
			
			
			/*
			 * // Destination path File dest = new
			 * File("./screenshots/"+testName+"+"+time+".png");
			 * 
			 * // Copy file try { FileUtils.copyFile(src, dest); } catch (IOException e) {
			 * // TODO Auto-generated catch block e.printStackTrace(); }
			 * 
			 * System.out.println("Screenshot captured successfully");
			 */
	}
	public void onTestSkipped(ITestResult result) {
		

		
	}
}
