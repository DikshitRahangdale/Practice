package Dropdowns;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;

public class HandleDropdown {
	WebDriver driver;
	ChromeOptions option;
	WebDriverWait wait;

	@Test
	public void handleDropdown() throws InterruptedException {

		WebElement dropdownCountry = driver.findElement(By.id("country"));
		Select countries = new Select(dropdownCountry);

		List<WebElement> allCountry = countries.getOptions();

		for (WebElement country : allCountry) {
			System.out.println(country.getText());
		}
		countries.selectByIndex(1);
		System.out.println(countries.getFirstSelectedOption().getText());
		countries.selectByValue("india");
		System.out.println(countries.getFirstSelectedOption().getText());
		countries.selectByVisibleText("Canada");
		System.out.println(countries.getFirstSelectedOption().getText());

		List<WebElement> rows = driver.findElements(By.xpath("//table[@name='BookTable']//tr"));
		int row = rows.size();

		List<WebElement> cells = driver.findElements(By.xpath("//table[@name='BookTable']//tr/th"));
		int cell = cells.size();

		for (int i = 2; i <= row - 1; i++) {
			for (int j = 1; j <= cell - 1; j++) {
				String names = driver.findElement(By.xpath("//table[@name='BookTable']//tr[" + i + "]/td[" + j + "]"))
						.getText();
				System.out.print(names + " | ");
			}
			//System.out.println();
			System.out.println("\n----------------------------------------");
		}

		String names = driver.findElement(By.xpath("//table[@name='BookTable']//tr[4]/td[2]")).getText();
		System.out.println(names);

		driver.navigate().to("https://demoqa.com/automation-practice-form");
		Thread.sleep(2000);
		try {
			wait.until(ExpectedConditions.elementToBeClickable(By.id("react-select-3-placeholder"))).click();

			List<WebElement> all = driver.findElements(By.xpath("//div[@id='react-select-3-listbox']/child::div"));
			for (WebElement opt : all) {
				System.out.println(opt.getText());
				driver.findElement(By.id("react-select-3-option-0")).click();
			}
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}

	@BeforeClass
	public void beforeClass() {
		option = new ChromeOptions();
		option.addArguments("--incognoti");
		driver = new ChromeDriver(option);
		wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		driver.get("https://testautomationpractice.blogspot.com/");

	}

	@AfterClass
	public void afterClass() {
		driver.close();
	}

}
