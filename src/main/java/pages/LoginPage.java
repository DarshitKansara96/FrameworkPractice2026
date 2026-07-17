package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage extends BasePage {

	public LoginPage(WebDriver driver) throws Exception {
		super(driver);
	}

	DashboardPage dp;
	AdminPage ap;

	private By userNameInput = By.xpath("//input[@name = 'username']");
	private By passwordInput = By.xpath("//input[@name = 'password']");
	private By loginButton = By.xpath("//button[@type ='submit']");
	private By forgetPasswordLink = By.xpath("//div[contains(@class , 'orangehrm-login-forgot')]");

	public void enterUsername(String username) {
		sendKeys(userNameInput, username);
	}

	public void enterPassword(String password) {
		sendKeys(passwordInput, password);
	}

	public void clickLogin() {
		click(loginButton);
	}

	public DashboardPage login(String username, String password) throws Exception {
		logger.info("Enter username");
		sendKeys(userNameInput, username);
		logger.info("Enter password");
		sendKeys(passwordInput, password);
		logger.info("click loginbutton");
		click(loginButton);
		logger.info("Login completed successfully");
		dp = new DashboardPage(driver);
		return dp;
	}

}
