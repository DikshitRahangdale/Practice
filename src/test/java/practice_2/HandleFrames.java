package practice_2;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;

public class HandleFrames {
	WebDriver driver;
	WebDriverWait wait;

	@Test
	public void f() {
      
		try {
		wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.xpath("//*[@name='globalSqa']")));
		// driver.switchTo().defaultContent();
		driver.switchTo().parentFrame();
		}catch(Exception e)
		{
			
		}
		driver.navigate().to("https://testautomationpractice.blogspot.com/");
		WebElement host = driver.findElement(By.cssSelector("#shadow_host"));
		SearchContext shado = host.getShadowRoot();
		WebElement head = shado.findElement(By.cssSelector("#shadow_content"));
		System.out.println(head.getText());
		
		

	}

	@BeforeClass
	public void beforeClass() {
		driver = new ChromeDriver();
		wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		driver.get("https://www.globalsqa.com/demo-site/frames-and-windows/");
	}

	@AfterClass
	public void afterClass() {
		driver.close();
	}

}
