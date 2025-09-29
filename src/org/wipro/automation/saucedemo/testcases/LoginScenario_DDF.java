package org.wipro.automation.saucedemo.testcases;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.wipro.automation.saucedemo.base.InitializeBrowser;
import org.wipro.automation.saucedemo.datagenerator.TestDataGenerator;
import org.wipro.automation.saucedemo.pages.LoginPage;

public class LoginScenario_DDF extends InitializeBrowser
{

	@Test(dataProvider="login_data", dataProviderClass=TestDataGenerator.class)
	public void tc01_validate_login_valid_credential(String username, String password) throws Exception
	{
		LoginPage login = new LoginPage(driver);
		
		login.enter_username(username);
		login.enter_password(password);
		login.click_loginbttn();
		
		Assert.assertEquals(driver.getCurrentUrl(), "https://www.facebook.com/");
		
	}
	
	
	
	
}
