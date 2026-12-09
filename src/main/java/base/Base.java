package base;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import driverFactory.DriverFactory;
import io.github.bonigarcia.wdm.WebDriverManager;
import utility.PropertyUtility;

public class Base {

	protected WebDriver driver;

	@BeforeMethod
	public void setup() throws Exception {

		PropertyUtility u = new PropertyUtility();
		String browser = u.getProperty("browser");

		switch (browser.toLowerCase()) {
		case "chrome":
			WebDriverManager.chromedriver().setup();
			driver = new ChromeDriver();
			break;

		case "firefox":
			driver = new FirefoxDriver();
			break;

		default:
			throw new IllegalArgumentException();
		}
		
		DriverFactory.setWebDriver(driver);

		driver.manage().window().maximize();
		String url = u.getProperty("url");
		driver.get(url);
	}

	@AfterMethod
	public void tearDown() {
		if (driver != null) {
	        driver.quit();
	        driver = null;
	    }

	}
}
