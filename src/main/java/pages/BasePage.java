package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class BasePage {
	
	private WebDriver driver;
	
	public BasePage(WebDriver driver) {
		this.driver = driver;
	}
	
	public void sendKeys(By locator , String value) {
		driver.findElement(locator).clear();
		driver.findElement(locator).sendKeys(value);
	}
	
	public void click(By locator) {
		driver.findElement(locator).click();
	}

}
