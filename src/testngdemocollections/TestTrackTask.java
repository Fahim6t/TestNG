package testngdemocollections;

import org.testng.annotations.Test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;

public class TestTrackTask {
  

  @DataProvider
  public Object[][] dp() {
    return new Object[][] {
      new Object[] { "testuser", "password123" },
      new Object[] { "1234", "127532" },
    };
  }
  
  
  
  @Test(dataProvider = "dp")
  public void login(String uname, String pword) {
	  
	  WebDriver driver = new ChromeDriver();
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));	
	  driver.get("https://testtrack.org/login-demo");
	  
	  WebElement username = driver.findElement(By.id("username"));
	  username.sendKeys(uname);
	  WebElement password = driver.findElement(By.id("password"));
	  password.sendKeys(pword);
	  
	  WebElement login = driver.findElement(By.id("login-submit"));
	  login.click();
	  
  }
  
 
  
  
  
  
}
