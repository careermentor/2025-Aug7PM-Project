package org.web.automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FetchDataRuntime 
{

	@Test
	public void login_funct() throws Exception
	{
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		String exp_URL = "https://www.facebook.com/";
		
		driver.get(exp_URL);
		
		String act_URL = driver.getCurrentUrl();
		System.out.println(act_URL);
		
		Assert.assertEquals(act_URL, exp_URL);
		
		//String exp_pagetitle = "Universal Orlando Products Hub - Universal Orlando";
		
		String act_pagetitle  = driver.getTitle();
		System.out.println(act_pagetitle);
		//Assert.assertEquals(act_pagetitle, exp_pagetitle);
		
		String exp_username = "Email address or phone number";
		String act_username = driver.findElement(By.id("email")).getAttribute("placeholder");
		System.out.println(act_username);
		
		Assert.assertEquals(act_username, exp_username);
		
		Assert.assertEquals(driver.findElement(By.name("login")).getText(), "Log in");
		
		System.out.println(driver.findElement(By.name("login")).getLocation());
		
		//System.out.println(driver.getPageSource());
		
		System.out.println(driver.findElement(By.name("login")).isEnabled());
		
	}
	
}
