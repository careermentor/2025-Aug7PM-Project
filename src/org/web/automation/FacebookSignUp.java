package org.web.automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class FacebookSignUp {

    public static void main(String[] args) {

        // Set the path to your ChromeDriver executable
        // System.setProperty("webdriver.chrome.driver", "path/to/your/chromedriver.exe");

        // Initialize WebDriver
        WebDriver driver = new ChromeDriver();

        // Navigate to the webpage (replace with the actual URL)
        driver.get("https://www.facebook.com/");
        driver.manage().window().maximize();

        try {
            // --- Fill Text Fields ---

        	driver.findElement(By.xpath("//a[text()='Create new account']")).click();        	
            // First name
            driver.findElement(By.name("firstname")).sendKeys("John");

            // Surname
            driver.findElement(By.name("lastname")).sendKeys("Doe");

            // Mobile number or email address
            driver.findElement(By.name("reg_email__")).sendKeys("john.doe@example.com");
            
            // Re-enter email (this field is often hidden until the first email is entered)
            // If the re-enter field becomes visible, you can use:
            // driver.findElement(By.name("reg_email_confirmation__")).sendKeys("john.doe@example.com");

            // New password
            driver.findElement(By.name("reg_passwd__")).sendKeys("YourSecurePassword123!");

            // --- Handle Dropdowns for Date of Birth ---

            // Day
            WebElement dayDropdown = driver.findElement(By.id("day"));
            Select selectDay = new Select(dayDropdown);
            selectDay.selectByValue("15");

            // Month
            WebElement monthDropdown = driver.findElement(By.id("month"));
            Select selectMonth = new Select(monthDropdown);
            selectMonth.selectByVisibleText("Oct"); // Selects by the visible text "Oct"

            // Year
            WebElement yearDropdown = driver.findElement(By.id("year"));
            Select selectYear = new Select(yearDropdown);
            selectYear.selectByValue("2017");

            // --- Select Gender Radio Button ---

            // Locate the 'Male' radio button using XPath based on its label
            WebElement maleRadioButton = driver.findElement(By.xpath("//label[text()='Male']/input"));
            maleRadioButton.click();

            // --- Submit the Form ---

            // Click the Sign Up button
            driver.findElement(By.name("websubmit")).click();
            
            System.out.println("Registration form submitted successfully!");

        } catch (Exception e) {
            System.out.println("An error occurred during script execution.");
            e.printStackTrace();
        } finally {
            // Wait for a few seconds to see the result before closing the browser
            try {
                Thread.sleep(5000); 
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            // Close the browser
          //  driver.quit();
        }
    }
}
