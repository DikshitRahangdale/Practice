package Tables;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Ignore;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;

public class PageTables {
	WebDriver driver;
	SoftAssert soft;
	WebDriverWait wait;

	// Verify that Apple price is 67
	@Ignore
	@Test
	public void handlePaginationTable() {
		String expectedFruit = "Apple";
		int expectedPrice = 67;
		Boolean flag = false;
		while (true) {
			List<WebElement> table = driver.findElements(By.xpath("//table[@class='table table-bordered']//tbody/tr"));
			WebElement nextButton = driver.findElement(By.xpath("//a[@aria-label='Next']"));
			String btnStatus = nextButton.getAttribute("aria-disabled").toString();

			for (int i = 1; i < table.size(); i++) {
				String fruits = driver
						.findElement(By.xpath("//table[@class='table table-bordered']//tbody/tr[" + i + "]/td[1]"))
						.getText();
				if (expectedFruit.equals(fruits.trim())) {
					String price = driver
							.findElement(By.xpath("//table[@class='table table-bordered']//tbody/tr[" + i + "]/td[2]"))
							.getText();
					int actualPrice = Integer.parseInt(price);

					if (expectedPrice == actualPrice) {
						flag = true;
						break;

					}

				}
			}

			if (btnStatus.contains("true"))
				break;

			nextButton.click();
		}

		soft.assertTrue(flag, "Price is not Matched");

	}

	@Test
	public void readAllTableValue() {
		while (true) {
			List<WebElement> row = driver.findElements(By.xpath("//table[@class='table table-bordered']//tbody/tr"));
			List<WebElement> cell = driver
					.findElements(By.xpath("//table[@class='table table-bordered']//thead//th"));

			WebElement nextButton = driver.findElement(By.xpath("//a[@aria-label='Next']"));
			String btnStatus = nextButton.getAttribute("aria-disabled").toString();

			for (int i = 1; i < row.size(); i++) {
				for (int j = 1; j <=cell.size(); j++) {

					String fruits = driver 
							.findElement(By
									.xpath("//table[@class='table table-bordered']//tbody/tr[" + i + "]/td[" + j + "]"))
							.getText();

					System.out.print(fruits+" ");
				}
				System.out.println("\n--------------------------------------------");

			}

			if (btnStatus.contains("true"))
				break;

			nextButton.click();
		}

	}

	@BeforeClass
	public void beforeClass() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		soft = new SoftAssert();
		wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers");
	}

	@AfterClass
	public void afterClass() {

		driver.close();
		soft.assertAll();
	}

}
