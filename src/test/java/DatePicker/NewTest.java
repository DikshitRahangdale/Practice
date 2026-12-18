package DatePicker;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterClass;

public class NewTest {
	WebDriver driver;
	Actions mouse;

	@Test
	public void handleMultipleWindow() {
		WebElement udem = driver.findElement(By.linkText("Udemy Courses"));

		String homeWindow = driver.getWindowHandle();

		mouse.moveToElement(udem).keyDown(Keys.CONTROL).click(udem).keyUp(Keys.CONTROL).perform();
		Set<String> ids = driver.getWindowHandles();
		for (String id : ids) {
			driver.switchTo().window(id);
			if (driver.getWindowHandle().equals(homeWindow)) {
				System.out.println(driver.getCurrentUrl());
				driver.close();
			}
		}

	}

	@BeforeClass
	public void beforeClass() {
		driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		mouse = new Actions(driver);
		driver.get("https://testautomationpractice.blogspot.com/");
	}

	@AfterClass
	public void afterClass() {
		driver.quit();
	}

}
