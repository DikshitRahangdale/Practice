package Utility;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Ignore;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;

public class TakesScreeenShots {
	WebDriver driver;
	JavascriptExecutor js;

	@Ignore
	@Test
	public void f() throws IOException {
		TakesScreenshot ts = (TakesScreenshot) driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		File dest = new File(System.getProperty("user.dir") + "/src/test/resources/test4.jpg");
		FileUtils.copyFile(src, dest);
	}

	@Test
	public void javaScriptExecutor() {
		WebElement startBtn = driver.findElement(By.name("start"));
		js.executeScript("arguments[0].click();", startBtn);

		WebElement name = driver.findElement(By.id("name"));
		js.executeScript("arguments[0].value='Testing';", name);

		js.executeScript("arguments[0].scrollIntoView(true);", startBtn);
	}

	@BeforeClass
	public void beforeClass() {
		driver = new ChromeDriver();
		js = (JavascriptExecutor) driver;
		driver.get("https://testautomationpractice.blogspot.com/");
	}

	@AfterClass
	public void afterClass() {
		driver.close();
	}

}
