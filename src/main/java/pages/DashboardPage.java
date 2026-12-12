package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DashboardPage extends BasePage {

	public DashboardPage(WebDriver driver) throws Exception {
		super(driver);
	}

	private By checkHeader = By.xpath("//span/h6[text() = 'Dashboard']");
	private By checkProfileIcon = By.xpath("//span[contains(@class , 'userdropdown-tab')]");
	
	private By adminPage = By.xpath("//span[text() = 'Admin']");

	public boolean isDashboardDisplayed() {
		
		return isDisplayed(checkHeader) && isDisplayed(checkProfileIcon) && (getCurrentURL().contains("dashboard"));
	}
	
	public AdminPage openAdminPage() throws Exception {
		click(adminPage);
		return new AdminPage(driver);
	}
}
