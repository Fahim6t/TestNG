package testngdemocollections;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class FirstDemo {
	@Test
	public void login() throws InterruptedException {
		WebDriver wb = new ChromeDriver();
		wb.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		wb.manage().window().maximize();
		Thread.sleep(2000);
		System.out.println(wb.getTitle());
		WebElement userName = wb.findElement(By.name("username"));
		userName.sendKeys("Admin");
		WebElement password = wb.findElement(By.name("password"));
		password.sendKeys("admin123");
		
		WebElement click = wb.findElement(By.xpath("//button[@type='submit']"));
		click.click();

		//wb.close();
	
	
	}

	

}
