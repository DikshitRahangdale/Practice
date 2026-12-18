package DatePicker;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;

public class CreateReuasbaleDtae {
	WebDriver driver;

	@Test
	public void handleDate() throws Exception {
		int date = 17;
		String expectedMonth = "December";
		int expectedYear = 2026;
		DatePageClasss selectDate = new DatePageClasss(driver);

		selectDate.clickCalendarIcon();
		String actualMonth = selectDate.getMonthYear()[0].trim();
		int actualYear = Integer.parseInt(selectDate.getMonthYear()[1].trim());

		if (actualMonth.equalsIgnoreCase(expectedMonth) && actualYear == expectedYear) {
			selectDate.selectDates(date);
		} else if (!actualMonth.equalsIgnoreCase(expectedMonth) && actualYear == expectedYear) {
			selectDate.clickMonthYearLabel();
			selectDate.selectMonths(expectedMonth);
			selectDate.selectDates(date);
		} else {
			selectDate.clickMonthYearLabel();
			selectDate.clickMonthYearLabel();
			selectDate.checkYearRange(expectedYear);
			selectDate.selectYear(expectedYear);
			selectDate.selectMonths(expectedMonth);
			selectDate.selectDates(date);

		}

	}

	@BeforeClass
	public void beforeClass() {

		driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers");
		driver.manage().window().maximize();
	}

	@AfterClass
	public void afterClass() {
		driver.close();
	}

}
