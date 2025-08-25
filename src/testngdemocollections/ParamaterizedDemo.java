package testngdemocollections;

import org.testng.annotations.Test;


import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ParamaterizedDemo {
  
	WebDriver wb;
	@Parameters({"usn","pswd"})
	@Test
    public void loginDemo(String usn, String pswd) {
		WebElement username = wb.findElement(By.name("username"));
		username.sendKeys(usn);
		WebElement password = wb.findElement(By.name("password"));
		password.sendKeys(pswd);
		WebElement button = wb.findElement(By.xpath("//button[@type='submit']"));
		button.click();
  }
  @BeforeTest
  public void beforeTest() throws InterruptedException {
	  wb = new ChromeDriver();
	  wb.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	  Thread.sleep(2000);
	  
  }


}
