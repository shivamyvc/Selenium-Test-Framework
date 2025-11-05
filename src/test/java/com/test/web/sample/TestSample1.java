package com.test.web.sample;

import java.util.HashMap;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.driver.factory.DriverFactory;
import com.saucedemo.Login.SLLoginPages;
import com.utilities.ExcelReportUtils;
import com.utilities.VerificationUtils;

import base.test.BaseTest;
import extent.utils.ExtentTestManager;

@Listeners(com.listeners.ExtentTestListener.class)
public class TestSample1 extends BaseTest {
//This w
	String errorMessage = "";

	VerificationUtils VP = new VerificationUtils(ExtentTestManager.getTest());

	@Test(dataProvider = "excelData")
	public void runTest(HashMap<String, String> data) throws InterruptedException {

		// Start Your Script Here
		System.out.println("Running test for: " + data.get("TestCaseID"));
		setReporData(data);

		// Initialize Driver Here
		WebDriver driver = DriverFactory.getDriver();
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
		SLLoginPages loginPage = new SLLoginPages(driver);
		loginPage.fillLoginFormAndLogin(data);
	
	}

	public void setReporData(HashMap<String, String> data) {
		// Setting up report for each test case
		ExcelReportUtils.getReport().clear();
		ExcelReportUtils.getReport().put("TestCaseID", data.get("TestCaseID"));
		ExcelReportUtils.getReport().put("TestDataID", data.get("TestDataID"));
		System.out.println("Test Case Description set report Data: " + data.get("Test Case Description"));
		ExcelReportUtils.getReport().put("Test Case Description", data.get("Test Case Description"));
		ExcelReportUtils.getReport().put("Expected", data.get("Expected"));
		ExcelReportUtils.getReport().put("Result", "FAIL");

		ExtentTestManager.getTest().getModel().setName(data.get("TestCaseID"));

		String desc = String.format("<h1 style='color:#2E86C1;font-family:Arial;'>" + "<b>%s - %s</b></h1>",
				data.get("TestCaseID"), data.get("Test Case Description"));

		ExtentTestManager.getTest().getModel().setDescription(desc);
		ExtentTestManager.getTest().assignCategory(String.format("<b>%s</b>",data.get("TestType")));
	}
}
