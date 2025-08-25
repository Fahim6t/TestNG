package testngdemocollections;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import com.google.common.io.Files;

public class SignupDemo {
  WebDriver driver;
	
	@Test
  public void signUP() throws IOException {
	  
	  driver = new ChromeDriver();
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	  driver.get("https://demoblaze.com/");
	  
	  
	  WebElement signupBtn = driver.findElement(By.id("signin2"));
	  signupBtn.click();
	  
	  WebElement username = driver.findElement(By.id("sign-username"));
	  username.sendKeys("fahim6t");
	  
	  WebElement password = driver.findElement(By.id("sign-password"));
	  password.sendKeys("12345");
	  
	  File file = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	  Files.copy(file, new File("C:\\Users\\fahim.i\\Desktop\\Screenshot.dummy.jpeg"));
	  
	  WebElement submit = driver.findElement(By.id("//button[@onclick='register()']"));
	  submit.click();
	  
  }
}
