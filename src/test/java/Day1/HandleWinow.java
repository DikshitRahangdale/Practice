package Day1;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class HandleWinow {
  @Test
  public void handleWindow() {
     
	  WebDriver driver=new ChromeDriver();
	  Actions mous=new Actions(driver);
       driver.get("https://testautomationpractice.blogspot.com/");
       
       List<WebElement> alltags=driver.findElements(By.tagName("a"));
       
       for(WebElement link:alltags)
       {
    	   if(!link.getAttribute("href").isEmpty())
    	   mous.moveToElement(link).keyDown(Keys.CONTROL).click().keyUp(Keys.CONTROL).perform();
       }
       
  }
}
