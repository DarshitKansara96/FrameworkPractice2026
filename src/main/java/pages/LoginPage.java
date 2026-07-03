package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

	public LoginPage(WebDriver driver) {
		super(driver);
	}

	private By userNameInput = By.name("username");
	private By passwordInput = By.name("password");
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
	
	public void login(String username , String password) {
		sendKeys(userNameInput, username);
		sendKeys(passwordInput, password);
		click(loginButton);
	}

}
