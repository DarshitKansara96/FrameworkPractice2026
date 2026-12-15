package base;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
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

	@BeforeMethod(alwaysRun = true)
	public void setup() throws Exception {
		
		System.out.println("========== BASE SETUP STARTED ==========");


		PropertyUtility u = new PropertyUtility();
		String browser = u.getProperty("browser");

		switch (browser.toLowerCase()) {
		case "chrome":
			WebDriverManager.chromedriver().setup();
			driver = new ChromeDriver();
			break;

		case "firefox":
			WebDriverManager.firefoxdriver().setup();
			FirefoxOptions options = new FirefoxOptions();
			options.addArguments("-headless");
			driver = new FirefoxDriver(options);
			break;

		default:
			throw new IllegalArgumentException();
		}
		
		DriverFactory.setWebDriver(driver);
		//below statements are temporary debug statements
		System.out.println("BASE DRIVER: " + driver);
		System.out.println("FACTORY DRIVER: " + DriverFactory.getDriver());

		driver.manage().window().maximize();
		String environment = System.getProperty("environment");
		if(environment == null || environment.isBlank()) {
			environment = "QA";
		}
		String url = u.getProperty(environment.toLowerCase()+ ".url");
		if(url==null || url.isBlank()) {
			throw new IllegalArgumentException("Invalid environment: " + environment);
		}
		System.out.println("Selected environment:" + environment);
		System.out.println("Selected URL:" + url);
		driver.get(url);
		
		System.out.println("========== BASE SETUP COMPLETED ==========");
	}

	@AfterMethod(alwaysRun = true)
	public void tearDown() {
		if (driver != null) {
	        driver.quit();
	        driver = null;
	    }

	}
}
