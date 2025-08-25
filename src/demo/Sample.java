package demo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Sample {
  @Test
  public void first() throws InterruptedException {
	  WebDriver wb = new ChromeDriver();
		//wb.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		System.out.println("First");
	  //wb.manage().window().maximize();
		Thread.sleep(2000);  
  }
}
