package firstpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class FileUploadDownload 
{

	@Test
	public void filedownload() throws Exception
	{
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://demoqa.com/upload-download");
		
		Thread.sleep(5000);
		
		//driver.findElement(By.xpath("//a[text()='Download']")).click();
		
		driver.findElement(By.id("uploadFile")).sendKeys("C:\\TestData\\abc.txt");
		;
	}
	
}
