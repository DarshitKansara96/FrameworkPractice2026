package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.Base;
import pages.LoginPage;
import utility.PropertyUtility;

public class LoginTest extends Base {
	LoginPage loginPage;
	
	
	@Test
	public void login() throws Exception {
		loginPage = new LoginPage(driver);
		PropertyUtility properties = new PropertyUtility();
		String username = properties.getProperty("username");
		String password = properties.getProperty("password");
		loginPage.login(username , password);
	}

}
