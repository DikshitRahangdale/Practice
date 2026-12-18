package practice_2;

import java.time.Duration;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Checkboxes {
	WebDriver driver;
	Wait<WebDriver> wait;
  @Test
  public void f() {
	Boolean statu=  wait.until(driver->driver.findElement(By.cssSelector("button.start"))).isDisplayed();
	Boolean radioStatu=wait.until(driver->driver.findElement(By.id("male"))).isSelected();
	Boolean dropdownStatus=wait.until(driver->driver.findElement(By.id("country"))).isEnabled();
	
	System.out.println(statu+" "+radioStatu+"     "+dropdownStatus);
  }
  
  @BeforeClass
  public void beforeClass()
  {
	  driver=new ChromeDriver();
	  driver.manage().window().maximize();
	  wait=new FluentWait<>(driver).withTimeout(Duration.ofSeconds(5)).pollingEvery(Duration.ofSeconds(1)).ignoring(NoSuchElementException.class);
	  driver.get("https://testautomationpractice.blogspot.com/");
	  
  }
  @AfterClass
  public void afterClass() {
	  driver.close();
  }
}
