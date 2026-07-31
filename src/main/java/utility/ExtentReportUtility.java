package utility;

import java.io.File;
import java.io.FileInputStream;
import java.text.DateFormat;
import java.text.SimpleDateFormat;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReportUtility {

	private static ExtentReports extent;
	private static ExtentSparkReporter spark;

	public static ExtentReports getReport() throws Exception {
		File file = new File(".\\Reports\\ExtentReport.html");
		if (extent == null) {
			spark = new ExtentSparkReporter(file);
			spark.config().setReportName("Practice Automation Framework");
			spark.config().setDocumentTitle("Automation Framework");
			spark.config().setTheme(Theme.STANDARD);
			spark.config().setTimeStampFormat("yyyy-MM-dd HH:mm:ss");
			extent = new ExtentReports();
			extent.attachReporter(spark);
			PropertyUtility pro = new PropertyUtility();
			String browser = pro.getProperty("browser");
			String osVersion = System.getProperty("os.version");
			String javaVersion = System.getProperty("java.version");
			extent.setSystemInfo("OS Version", osVersion);
			extent.setSystemInfo("Browser", browser);
			extent.setSystemInfo("Java Version", javaVersion);

		}
		return extent;
	}

	public static void flushReport() {
		if (extent != null) {
			extent.flush();
		}
	}

}
