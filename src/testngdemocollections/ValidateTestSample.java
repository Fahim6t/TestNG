package testngdemocollections;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class ValidateTestSample {
	
	WebDriver wb = new ChromeDriver();
  @Test(priority=1)
  public void validLogin() throws InterruptedException {
	  
		wb.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		wb.manage().window().maximize();
		Thread.sleep(2000);
		WebElement userName = wb.findElement(By.name("username"));
		userName.sendKeys("Admin");
		WebElement password = wb.findElement(By.name("password"));
		password.sendKeys("admin123");
		WebElement click = wb.findElement(By.xpath("//button[@type='submit']"));
		click.click();
		wb.navigate().back();
  }
  
  @Test(priority=2)
  public void invalidLogin() throws InterruptedException {
			wb.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
			wb.manage().window().maximize();
			Thread.sleep(2000);
			WebElement userName = wb.findElement(By.name("username"));
			userName.sendKeys("dmin");
			WebElement password = wb.findElement(By.name("password"));
			password.sendKeys("admin");
			WebElement click = wb.findElement(By.xpath("//button[@type='submit']"));
			click.click();
			
	  
  }
  
  
}
