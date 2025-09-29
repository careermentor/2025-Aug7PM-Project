package org.wipro.automation.saucedemo.utilities;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class CaptureScreenshot 
{

	public static void testresult(WebDriver driver, String name) throws IOException
	{
		
		TakesScreenshot ts = (TakesScreenshot) driver;   //take screenshot
		
		File f = ts.getScreenshotAs(OutputType.FILE);
		
		File fd = new File("./screenshot_oct2025/"+ name + ".png");
		
		
		String loc = "India";
		System.out.println("I live in " + loc + " in country");
		
		
		FileUtils.copyFile(f,fd);
		
	}
	
	
	
	
	
	
}
