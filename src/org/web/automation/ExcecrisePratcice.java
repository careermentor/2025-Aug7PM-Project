package org.web.automation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class ExcecrisePratcice 
{

	@Test
	public void login_funct() throws Exception
	{
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://www.automationexercise.com/login");  //default load time is 60 secs
		
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(400));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		driver.findElement(By.cssSelector("[data-qa='signup-name']")).sendKeys("santosh");
		
		driver.findElement(By.cssSelector("[data-qa='signup-email']")).sendKeys("santosh.modi.18jul@gmail.com");
		
		driver.findElement(By.cssSelector("[data-qa='signup-button']")).click();
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		
		wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(By.id("id_gender1"))));
		
		
		driver.findElement(By.id("id_gender1")).click();
	}
	
}
