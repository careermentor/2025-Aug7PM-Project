package org.web.automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class BrowserControls 
{

	@Test
	public void login_funct() throws Exception
	{
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://santoshmodi.com/");
		
		driver.findElement(By.xpath("//div[@id='ast-desktop-header']//div[text()='Buy Book']")).click();
		
		/*
		
		Thread.sleep(5000);
		
		driver.navigate().to("https://www.facebook.com/");
		
		Thread.sleep(5000);
		
		driver.navigate().back();
		
		Thread.sleep(5000);
		
		driver.navigate().forward();
		Thread.sleep(5000);
		
		driver.navigate().refresh();
		
		*/
		
		Thread.sleep(5000);
		
		//driver.close();
		
		driver.quit();
		
	}
	
}
