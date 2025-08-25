package testngdemocollections;

import org.testng.annotations.Test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;

public class DataProviderDemo {
  @Test(dataProvider = "dp")
  public void login(String uname, String pword) {
	  
	  WebDriver driver = new ChromeDriver();
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	  driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	  driver.manage().window().maximize();
	  
	  WebElement username = driver.findElement(By.name("username"));
	  username.sendKeys(uname);
	  WebElement password = driver.findElement(By.name("password"));
	  password.sendKeys(pword);
	  
	  WebElement login = driver.findElement(By.xpath("//button[@type='submit']"));
	  login.click();
	  
	  driver.quit();
	  
  }

  @DataProvider
  public Object[][] dp() {
    return new Object[][] {
      new Object[] { "Admin", "admin123" },
      new Object[] { "admin", "12345" },
      new Object[] { "admin1", "12345" },
    };
  }
}
