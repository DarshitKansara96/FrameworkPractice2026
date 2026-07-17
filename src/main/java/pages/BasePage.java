package pages;

import java.time.Duration;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.core.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import utility.PropertyUtility;

public class BasePage {

	protected WebDriver driver;
	private WebDriverWait wait;
	private Actions action;
	private JavascriptExecutor js;
	protected Logger logger;
	
	// WebElement element;

	public BasePage(WebDriver driver) throws Exception {
		this.driver = driver;
		PropertyUtility pro = new PropertyUtility();
		String time = pro.getProperty("explicitWait");
		int waitTime = Integer.parseInt(time);
		wait = new WebDriverWait(driver, Duration.ofSeconds(waitTime));
		action = new Actions(driver);
		js = (JavascriptExecutor) driver;
		logger = (Logger) LogManager.getLogger(this.getClass());
		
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
	
	public void mouseHover(By locator) {
		action.moveToElement(getElement(locator)).build().perform();
	}
	
	public void doubleClick(By locator) {
		action.doubleClick(getElement(locator)).build().perform();
	}
	
	public void rightClick(By locator) {
		action.contextClick(getElement(locator)).build().perform();
	}
	
	public void dragAndDrop(By source , By target) {
		action.dragAndDrop(getElement(source), getElement(target)).build().perform();
	}
	
	// perform click operation using javascript.
	public void javascriptClick(By locator) {
		js.executeScript("arguments[0].click();", getElement(locator));
	}
	
	// you can add true or false options inside the scrollIntoView 
	// true will scroll the page at the top of the viewport and false will scroll the page at the bottom of the viewport.
	public void scrollIntoView(By locator) {
		js.executeScript("arguments[0].scrollIntoView();", getElement(locator));
	}

}
