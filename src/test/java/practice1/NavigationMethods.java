package practice1;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;

public class NavigationMethods {
	WebDriver driver;
  @Test
  public void f() {
	 // driver.navigate().to(null);
	  driver.navigate().refresh();
	  driver.navigate().back();
	  driver.navigate().refresh();   
  }
  @BeforeClass
  public void beforeClass() {
	  driver=new ChromeDriver();
  }

  @AfterClass
  public void afterClass() {
  }

}
