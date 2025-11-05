package base.test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.driver.factory.DriverFactory;
import com.utilities.ConfigReader;
import com.utilities.ExcelReportUtils;
import com.utilities.ExcelUtils;

public class BaseTest {
	protected List<HashMap<String, String>> testData;
	protected static String testCaseFilePath = ConfigReader.getProperty("excel.testCase.path");
	protected static ExtentReports extent;
	protected static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

//This was working
	@BeforeClass(alwaysRun = true)
	public void initialize() {
		testData = ExcelUtils.getExcelData(testCaseFilePath, "Login_Test Cases");

		ExcelReportUtils.getReport().put("TestCaseID", "");
		ExcelReportUtils.getReport().put("TestDataID", "");
		ExcelReportUtils.getReport().put("Test Case Description", "");
		ExcelReportUtils.getReport().put("Expected", "");
		ExcelReportUtils.getReport().put("Actual", "");
		ExcelReportUtils.getReport().put("Result", "FAIL");
		ExcelReportUtils.getReport().put("Failure", "");
		ExcelReportUtils.getReport().put("Error", "");
		ExcelReportUtils.getReport().put("Comments", "");

		ExcelReportUtils.setHeaders(new ArrayList<>(ExcelReportUtils.getReport().keySet()));
	}

	@DataProvider(name = "excelData", parallel = true)
	public Object[][] provideData() {
		Object[][] data = new Object[testData.size()][1];
		for (int i = 0; i < testData.size(); i++) {
			data[i][0] = testData.get(i);
		}
		return data;
	}

	/**
	 * Use ITestResult to obtain the parameters passed by DataProvider. TestNG
	 * guarantees only one special injection type in @BeforeMethod; ITestResult is
	 * convenient because it also carries metadata about the test invocation.
	 */
	@BeforeMethod(alwaysRun = true)
	public void initDriver(ITestResult result) {
		Object[] params = result.getParameters();
		if (params == null || params.length == 0 || params[0] == null) {
			throw new IllegalStateException("No DataProvider parameters found for this test invocation.");
		}

		@SuppressWarnings("unchecked")
		HashMap<String, String> data = (HashMap<String, String>) params[0];

		// 1) Create driver for this test/thread using browser from Excel
		String browser = data.get("Browser");
		if (browser == null || browser.trim().isEmpty()) {
			browser = ConfigReader.getProperty("default.browser", "chrome"); // fallback
		}
		DriverFactory.setDriver(browser);

	}

	@AfterMethod(alwaysRun = true)
	public void tearDown() {
		DriverFactory.quitDriver();
	}

}
