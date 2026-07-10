package pages;

import java.util.List;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class AdminPage extends BasePage {

	public AdminPage(WebDriver driver) throws Exception {
		super(driver);
	}

	private By checkAdminPage = By.xpath("//span/h6[text() = 'Admin']");
	private By userNameInput = By
			.xpath("//label[text() = 'Username']/ancestor::div[contains(@class , 'oxd-input-group')]//input");
	private By search = By.xpath("//button[@type='submit']");
	private By reset = By.xpath("//button[normalize-space()='Reset']");
	private By userrows = By.xpath("//div[@role='row']/ancestor::div[contains(@class , 'oxd-table-card')]");
	private By currentCell = By.xpath(".//div[@role = 'cell']");
	private By openEdit = By.xpath(".//i[contains(@class , 'oxd-icon bi-pencil-fill')]");

	public boolean isAdminPageOpened() {
		return getCurrentURL().contains("admin");
	}

	public boolean isAdminPageDisplayed() {
		return isDisplayed(checkAdminPage);
	}

	public void searchByUsername(String username) {
		sendKeys(userNameInput, username);
	}

	public void clickSearch() {
		click(search);
	}
	
	public void editUser(String username) {
		List<WebElement> rows = driver.findElements(userrows);
		for(WebElement row : rows) {
			List<WebElement> cells = row.findElements(currentCell);
			if(cells.get(1).getText().trim().equalsIgnoreCase(username)) {
				row.findElement(openEdit).click();
				return;
			}
			
		}
		throw new NoSuchElementException("Users:" + username + "Not found");
	}

}
