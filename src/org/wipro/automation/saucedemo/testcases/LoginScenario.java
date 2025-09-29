package org.wipro.automation.saucedemo.testcases;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.wipro.automation.saucedemo.base.InitializeBrowser;
import org.wipro.automation.saucedemo.pages.LoginPage;

public class LoginScenario extends InitializeBrowser
{

	@Test
	public void tc01_validate_login_valid_credential() throws Exception
	{
		LoginPage login = new LoginPage(driver);
		
		login.enter_username("user1");
		login.enter_password("pass1234");
		login.click_loginbttn();
		
		Assert.assertEquals(driver.getCurrentUrl(), "https://www.facebook.com/");
		
	}
	
}
