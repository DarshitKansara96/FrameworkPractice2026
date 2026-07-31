package listeners;

import java.util.Set;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.core.Logger;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import driverFactory.DriverFactory;
import utility.ExtentReportUtility;
import utility.ScreenShotUtility;

public class TestListeners implements ITestListener {

	private static ThreadLocal<ExtentTest> test = new ThreadLocal<ExtentTest>();
	// ExtentTest test = ExtentReportUtility.getReport().createTest("Test Demo");

	private static ExtentReports report;
	ScreenShotUtility su;
	Logger logger = (Logger) LogManager.getLogger(this.getClass());

	public void onTestStart(ITestResult result) {
		String testName = result.getMethod().getMethodName();
		test.set(report.createTest(testName));
		logger.info("Test execution started:" + " " + testName);
		// get result
	}

	public void onTestSuccess(ITestResult result) {
		String testPass = result.getMethod().getMethodName();
		test.get().pass("Test executed successfully" + " " + testPass);
		logger.info("Test executed successfully" + " " + testPass);
	}

	public void onTestFailure(ITestResult result) {
		test.get().fail(result.getThrowable());
		logger.error("Test failed : " + " " + result.getThrowable());
	WebDriver driver = DriverFactory.getDriver();
		su = new ScreenShotUtility();
		try {
			String screenshotName = su.captureScreenshot(result.getMethod().getMethodName());
			test.get().addScreenCaptureFromPath(screenshotName);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			logger.error("Unable to capture the screenshot", e);
		}

	}

	public void onTestSkipped(ITestResult result) {
		test.get().skip("Test case skipped:" + " " + result.getThrowable());
		logger.info("Test skipped:" + " " + result.getThrowable());
	}

	public void onStart(ITestContext context) {
		try {
			report = ExtentReportUtility.getReport();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public void onFinish(ITestContext context) {
		ExtentReportUtility.flushReport();
	}

}
