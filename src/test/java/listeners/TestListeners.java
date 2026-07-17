package listeners;

import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import utility.ExtentReportUtility;

public class TestListeners implements ITestListener {
	
	ExtentTest test = ExtentReportUtility.getReport().createTest("Test Demo");

	public void onTestStart(ITestResult result) {
		// get result
	}
	
	public void onTestFinish(ITestResult result) {
		// get result
	}
	
	public void onTestSuccess(ITestResult result) {
		// get result
	}
	
	public void onTestFailure(ITestResult result) {
		// get result
	}
	
	public void onStart(ITestResult result) {
		// get result
	}
	
}
