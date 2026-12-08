package GreenKart;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import org.testng.annotations.BeforeClass;

import java.time.Duration;
import java.time.LocalDate;
import java.time.Month;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;

public class HandlingDate {

	public WebDriver driver;
	public WebDriverWait wait;
	public Actions mouse;
	public SoftAssert soft;
	public JavascriptExecutor js;

	@FindBy(css = "div.react-date-picker__inputGroup")
	WebElement dateField;

	@FindBy(css = ".react-calendar__navigation__label__labelText")
	WebElement monthYear;

	@FindBy(xpath = "//button[not(contains(@class,'neighboringMonth'))]//abbr")
	List<WebElement> dates;

	@FindBy(css = ".react-calendar__year-view__months__month abbr")
	List<WebElement> monthText;

	@FindBy(css = ".react-calendar__decade-view__years__year")
	List<WebElement> actualyears;

	@FindBy(css = ".react-calendar__navigation__prev-button")
	WebElement preArrow;

	@BeforeClass
	public void beforeClass() {
		DriverManager.setDriver(new ChromeDriver());
		DriverManager.getDriver().manage().window().maximize();
		wait = new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(10));
		mouse = new Actions(DriverManager.getDriver());
		soft = new SoftAssert();
		js = (JavascriptExecutor) DriverManager.getDriver();
		PageFactory.initElements(DriverManager.getDriver(), this);
		DriverManager.getDriver().get("https://rahulshettyacademy.com/seleniumPractise/#/offers");

	}

	@Test
	public void handleDtae() {
		DatePicker datepick = new DatePicker(DriverManager.getDriver());
		//dateField.click();
		datepick.selectDate(28, 11, 2020);
	}

	@AfterClass
	public void afterClass() {
		DriverManager.getDriver().quit();
		soft.assertAll();
		DriverManager.removeDriver();

	}

}