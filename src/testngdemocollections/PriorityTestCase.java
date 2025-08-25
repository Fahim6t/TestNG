package testngdemocollections;

import org.testng.SkipException;
import org.testng.annotations.Test;

public class PriorityTestCase {
  @Test(priority='b')
  public void a() {
	  System.out.println("one");
  }
  @Test(priority=-1)
  public void b() {
	  throw new SkipException("Not need to run");
	  //System.out.println("two");
  }
  @Test(priority='c')
  public void c() {
	  System.out.println("three");
  }
  @Test(priority=1)
  public void d() {
	  System.out.println("four");
  }
  
  @Test(priority=2)
  public void e() {
	  System.out.println("five");
  }
  
  @Test(enabled=true)
  public void f() {
	  System.out.println("five");
  }
}
