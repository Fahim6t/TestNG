package testngdemocollections;

import org.testng.annotations.Test;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
//import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;

public class CrossBrowserTesting {
  @Test
  @Parameters({"browser","uname","pword"})
  public void browser(String s,String uname,String pword) throws Exception {
	  WebDriver driver;
	  
	  if(s.equalsIgnoreCase("chrome")) {
		driver = new ChromeDriver();  
	  }else if(s.equalsIgnoreCase("firefox")) {
		 driver = new FirefoxDriver(); 
	  }else if(s.equalsIgnoreCase("edge")) {
		  driver = new EdgeDriver();
	  }else {
		  throw new Exception("Invalid input!!");
	  }
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	  driver.get("https://testtrack.org/login-demo");
	  
	  
	  
  }

//  @DataProvider
//  public Object[][] dp() {
//    return new Object[][] {
//      new Object[] { 1, "a" },
//      new Object[] { 2, "b" },
//    };
//  }
}
