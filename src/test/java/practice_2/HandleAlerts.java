package practice_2;

import org.testng.annotations.Test;

import org.testng.annotations.BeforeClass;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;

public class HandleAlerts {
	WebDriver driver;

	@Test
	public void handleAlert() {
		driver.findElement(By.id("alertBtn")).click();
		Alert alert=driver.switchTo().alert();
		alert.accept();
		
		WebElement confrAlert=driver.findElement(By.id("confirmBtn"));
		confrAlert.click();
		Alert alert2=driver.switchTo().alert();
		System.out.println(alert2.getText());
		alert2.dismiss();
		
		WebElement confirm=driver.findElement(By.id("promptBtn"));
		confirm.click();
		Alert alert3=driver.switchTo().alert();
		alert3.sendKeys("Dikshit R");
		alert3.accept();
		
		

	}

	@BeforeClass
	public void beforeClass() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://testautomationpractice.blogspot.com/");
	}

	@AfterClass
	public void afterClass() {
		driver.close();
	}

}
