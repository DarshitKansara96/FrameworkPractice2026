package base;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import driverFactory.DriverFactory;

public class Base {
	
	@BeforeSuite
	public void setup() {
		DriverFactory.setWebDriver(new ChromeDriver());
		DriverFactory.getDriver().get("");
	}
	
	@AfterSuite
	public void tearDown() {
		//DriverFactory.getDriver().close();
		if(DriverFactory.getDriver()!=null) {
		DriverFactory.getDriver().quit();
		DriverFactory.removeDriver();
	}
	}

}
