package org.wipro.automation.saucedemo.datagenerator;

import org.testng.annotations.DataProvider;

public class TestDataGenerator 
{

	@DataProvider(name="login_data")
	public Object[][] login_testdata()
	{
		//String data1 = "user1";
		//Object[] data2 = {"user1","pass1"};
		Object[][] data3 = {{"user1","pass1"},{"user2","pass2"},{"user3","pass3"}};
		return data3;
		
	}
	
	@DataProvider(name="signup_data")
	public Object[][] signup_testdata()
	{
		//String data1 = "user1";
		//Object[] data2 = {"user1","pass1"};
		Object[][] data3 = {{"David","Lee","15","Jul","1990"},{"John","Seo","16","Aug","1991"}};
		return data3;
		
	}
	
}
