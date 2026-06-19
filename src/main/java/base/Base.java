package base;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import driverFactory.DriverFactory;

public class Base {

	@BeforeSuite
	public void setup() throws Exception {
		DriverFactory.setWebDriver(new ChromeDriver());
		FileInputStream fis = new FileInputStream(".//config.properties");
		Properties p = new Properties();
		p.load(fis);
		String URL = p.getProperty("url");
		DriverFactory.getDriver().get(URL);
	}

	@AfterSuite
	public void tearDown() {
		// DriverFactory.getDriver().close();
		if (DriverFactory.getDriver() != null) {
			DriverFactory.getDriver().quit();
			DriverFactory.removeDriver();
		}
	}

}
