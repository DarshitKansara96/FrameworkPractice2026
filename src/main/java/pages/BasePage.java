package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import utility.PropertyUtility;

public class BasePage {

	protected WebDriver driver;
	private WebDriverWait wait;
	// WebElement element;

	public BasePage(WebDriver driver) throws Exception {
		this.driver = driver;
		PropertyUtility pro = new PropertyUtility();
		String time = pro.getProperty("explicitWait");
		int waitTime = Integer.parseInt(time);
		wait = new WebDriverWait(driver, Duration.ofSeconds(waitTime));
	}

	public WebElement getElement(By locator) {
		WebElement element = driver.findElement(locator);
		return element;

	}

	public void waitForVisibility(By locator) {
		wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	}

	public void waitForClickability(By locator) {
		wait.until(ExpectedConditions.elementToBeClickable(locator));
	}

	public void sendKeys(By locator, String value) {
		waitForVisibility(locator);
		getElement(locator).clear();
		getElement(locator).sendKeys(value);
	}
	
	public void getText(By locator) {
	waitForVisibility(locator);
	getElement(locator).getText();
	}

	public void click(By locator) {
		waitForClickability(locator);
		getElement(locator).click();
	}

	public boolean isDisplayed(By locator) {
		waitForVisibility(locator);
		return getElement(locator).isDisplayed();
	}

	protected String getCurrentURL() {
		return driver.getCurrentUrl();
	}

}
