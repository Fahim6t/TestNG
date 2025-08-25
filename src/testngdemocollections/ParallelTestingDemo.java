package testngdemocollections;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class ParallelTestingDemo {
  
	WebDriver driver;
	
	@Test(priority=1)
  public void loginChrome() {
		driver = new ChromeDriver();
		driver.get("https://testtrack.org/login-demo");
		
		  WebElement username = driver.findElement(By.id("username"));
		  username.sendKeys("admin");
		  WebElement password = driver.findElement(By.id("password"));
		  password.sendKeys("1234");
		  
		  WebElement login = driver.findElement(By.id("login-submit"));
		  login.click();
		  
	}
	@Test(priority=0)
	  public void loginEdge() {
		driver = new EdgeDriver();
		driver.get("https://testtrack.org/login-demo");
		
		  WebElement username = driver.findElement(By.id("username"));
		  username.sendKeys("admin");
		  WebElement password = driver.findElement(By.id("password"));
		  password.sendKeys("1234");
		  
		  WebElement login = driver.findElement(By.id("login-submit"));
		  login.click();

	}
	@Test
	  public void loginFirefox() {
		driver = new FirefoxDriver();
		driver.get("https://testtrack.org/login-demo");
		
		  WebElement username = driver.findElement(By.id("username"));
		  username.sendKeys("admin");
		  WebElement password = driver.findElement(By.id("password"));
		  password.sendKeys("1234");
		  
		  WebElement login = driver.findElement(By.id("login-submit"));
		  login.click();

	  }
}
