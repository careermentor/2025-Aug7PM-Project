package org.web.automation;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class FirstAutomation 
{
	
	WebDriver driver;
	
	@BeforeMethod
	public void launchbrowser()
	{
		
		driver= new ChromeDriver();
		
		
		driver.get("https://www.facebook.com/");
	}
	
	@AfterMethod
	public void closeBrowser()
	{
		driver.close();
	
	}
	

	@Test
	public void login_funct()
	{
		
		
	WebElement username = 	driver.findElement(By.id("email"));
	username.sendKeys("standard_user");
	
	username.clear();
	
	username.sendKeys("locked_out_user");
	
	//driver.findElement(By.name("pass")).sendKeys("pass1234");
	
	//driver.findElement(By.cssSelector("[type='submit']")).click();
	
	
		
	}
	
	
	@Test
	public void signup_funct()
	{
		driver.findElement(By.linkText("Create new account")).click();
		
		driver.findElement(By.name("firstname")).sendKeys("John");
		
		driver.findElement(By.name("firstname")).sendKeys("Lex");
		
		List<WebElement> dob = driver.findElements(By.cssSelector("[class='_9407 _5dba _9hk6 _8esg']"));
		
		
		Select day = new Select(dob.get(0));
		
		//Select day = new Select(driver.findElement(By.name("birthday_day")));
		
		day.selectByIndex(2); //3
		//day.selectByValue("2");  //2
		//day.selectByVisibleText("5"); //5
		//day.selectByContainsVisibleText("5");
		
		//day.deselectAll();
		//day.deselectByIndex(2);
		
		
		List<WebElement> gender = driver.findElements(By.cssSelector("[class='_5k_2 _5dba']"));
		//System.out.println(gender.size());
		
		gender.get(1).click();
		
		
	
	}
	
}
