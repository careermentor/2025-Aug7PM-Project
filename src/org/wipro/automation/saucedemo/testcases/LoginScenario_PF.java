package org.wipro.automation.saucedemo.testcases;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.wipro.automation.saucedemo.base.InitializeBrowser;
import org.wipro.automation.saucedemo.pages.LoginPage_PF;

public class LoginScenario_PF extends InitializeBrowser
{

	@Test
	public void tc01_validate_login_valid_credential() throws Exception
	{
		LoginPage_PF login = new LoginPage_PF(driver);
		
		login.enter_username("user1");
		login.enter_password("pass1234");
		login.click_loginbttn();
		
		Assert.assertEquals(driver.getCurrentUrl(), "https://www.facebook.com/");
		
	}
	
}
