package org.wipro.automation.saucedemo.testcases;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.wipro.automation.saucedemo.base.InitializeBrowser;
import org.wipro.automation.saucedemo.pages.SignupPage;

public class SignupScenario_DDF extends InitializeBrowser
{

	@Test
	public void tc02_validate_signup_valid_credential() throws Exception
	{
		SignupPage sign = new SignupPage(driver);
		
		sign.click_createnewaccountbttn();
		sign.enter_firstname("John");
		sign.enter_lastname("Lee");
		sign.select_dob_day("18");
		sign.select_dob_month("Jul");
		sign.select_dob_year("1990");
		
		sign.click_gender_male();
		sign.enter_username("user2");
		sign.enter_password("pass12345");
		sign.click_signupbttn();
		
		
		
	}
	
}
