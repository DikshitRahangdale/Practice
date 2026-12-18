package practice_2;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.AfterClass;

public class ActionsClassMethods {
	WebDriver driver;
	Actions mouse;
	
	@FindBy(xpath="//h4[text()='Apple - 1 Kg']/preceding-sibling::div")
	WebElement productImage;
  @Test
  public void moveElment() {
	  mouse.moveToElement(productImage).perform();
	  
  }
  @BeforeClass
  public void beforeClass() {
	  driver=new ChromeDriver();
	  mouse=new Actions(driver);
	  PageFactory.initElements(driver,this);
	  driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
	  
  }

  @AfterClass
  public void afterClass() {
	  driver.close();
	 
  }

}
