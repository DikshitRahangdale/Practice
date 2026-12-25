package practice_2;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;

public class ChromeOptionsClass {
	WebDriver driver;
	ChromeOptions option;
	WebDriverWait wait;
  @Test
  public void f() {
	  JavascriptExecutor js=(JavascriptExecutor)driver;
	  js.executeScript("window.scrollTo(0,document.body.scrollHeight);");
	  
  }
  @BeforeClass
  public void beforeClass() {
	  option=new ChromeOptions();
	  option.addArguments("--headless=new","--start-maximized","--incognito","--disable-notifications");
	  option.setAcceptInsecureCerts(true);
	  driver=new ChromeDriver(option);
	  wait=new WebDriverWait(driver,Duration.ofSeconds(5));
	  driver.get("https://www.pexels.com/");
	  wait.until(ExpectedConditions.urlContains("pexels"));
	  
  }

  @AfterClass
  public void afterClass() {
	  driver.close();
  }

}
