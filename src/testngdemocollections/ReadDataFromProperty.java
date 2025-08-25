package testngdemocollections;

import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class ReadDataFromProperty {
  @Test
  public void f() throws IOException {
	  
	  FileReader fr = new FileReader("C:\\Users\\fahim.i\\eclipse-drive\\TestNG\\src\\testngdemocollections\\data.properties");
	  Properties p = new Properties();
	  p.load(fr);
	  WebDriver d = new ChromeDriver();
	  d.get(p.getProperty("url"));
  }
}
