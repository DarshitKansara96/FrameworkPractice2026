package driverFactory;

import org.openqa.selenium.WebDriver;

public class DriverFactory {

	private static ThreadLocal<WebDriver> driver = new ThreadLocal<WebDriver>();
	
	public static WebDriver getDriver() {
		return driver.get();	
	}
	
	public static void setWebDriver(WebDriver d) {
		driver.set(d);
	}
	
	public static void removeDriver() {
		driver.remove();
	}
	
	}
	
	


