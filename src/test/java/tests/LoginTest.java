package tests;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import base.Base;
import listeners.RetryAnalyzer;
import listeners.RetryTransformer;
import listeners.TestListeners;
import pages.AdminPage;
import pages.DashboardPage;
import pages.LoginPage;
import utility.PropertyUtility;

@Listeners({RetryTransformer.class , TestListeners.class})

public class LoginTest extends Base {
	
	LoginPage loginPage;
	DashboardPage dashboardPage;
	AdminPage adminPages;
	
	@Test()
	public void login() throws Exception {
		loginPage = new LoginPage(driver);
		PropertyUtility properties = new PropertyUtility();
		String username = properties.getProperty("username");
		String password = properties.getProperty("password");
		
		dashboardPage = loginPage.login(username , password);
		
		Assert.assertTrue(dashboardPage.isDashboardDisplayed());
		adminPages = dashboardPage.openAdminPage();
		Assert.assertTrue(adminPages.isAdminPageOpened());
		Assert.assertTrue(adminPages.isAdminPageDisplayed());
		String adminUsername = properties.getProperty("adminUsername");
		adminPages.searchByUsername(adminUsername);
		adminPages.clickSearch();
		Thread.sleep(5000);
		adminPages.editUser(adminUsername);
	}

}
