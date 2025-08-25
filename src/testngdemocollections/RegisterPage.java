package testngdemocollections;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class RegisterPage {
	
	WebDriver wb;
	@Parameters({"fname","lname","addrs","eml","num"})
	@Test(priority=2)
	public void addData(String fname,String lname,String addrs,String eml,String num) throws InterruptedException {
		wb.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebElement firstName = wb.findElement(By.xpath("//input[@placeholder='First Name']"));
		firstName.sendKeys(fname);
		WebElement lastName = wb.findElement(By.xpath("//input[@placeholder='Last Name']"));
		lastName.sendKeys(lname);
		WebElement address = wb.findElement(By.xpath("//textarea[@rows='3']"));
		address.sendKeys(addrs);
		WebElement email = wb.findElement(By.xpath("//input[@type='email']"));
		email.sendKeys(eml);
		WebElement phoneNumber = wb.findElement(By.xpath("//input[@type=\"tel\"]"));
		phoneNumber.sendKeys(num);
		
		
		
	}
	
	@BeforeTest
	public void beforeTest() throws InterruptedException {
	  wb = new ChromeDriver();
	  wb.get("https://demo.automationtesting.in/Register.html");
	  Thread.sleep(2000);
	  
  }
}
