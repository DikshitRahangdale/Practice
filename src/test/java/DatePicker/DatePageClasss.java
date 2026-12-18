package DatePicker;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DatePageClasss {
	WebDriver driver;

	@FindBy(css = ".react-date-picker__calendar-button")
	WebElement calendarIcon;

	@FindBy(xpath = "//button[contains(@class,'react-calendar__month-view__days__day') and not(contains(@class,'neighboringMonth'))]")
	List<WebElement> allDates;

	@FindBy(css = ".react-calendar__navigation__label__labelText")
	WebElement monthyearLabel;

	@FindBy(css = ".react-calendar__year-view__months__month")
	List<WebElement> months;

	@FindBy(css = ".react-calendar__navigation__label__labelText--from")
	WebElement yearsLabel;

	@FindBy(css = ".react-calendar__decade-view__years__year")
	List<WebElement> allYears;

	@FindBy(css = ".react-calendar__navigation__prev-button")
	WebElement calendarPreviousBtn;

	@FindBy(css = ".react-calendar__navigation__next-button")
	WebElement calendarNextBtn;

	public DatePageClasss(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public void clickCalendarIcon() {
		calendarIcon.click();
	}

	public void selectDates(int date) throws Exception {
		Boolean flag = false;
		for (int i = 0; i < allDates.size(); i++) {
			int dat = Integer.parseInt(allDates.get(i).getText());
			if (dat == date) {
				allDates.get(i).click();
				flag = true;
				break;
			}

		}
		if (!flag)
			throw new Exception("Date is not matching or Invalid Date");

	}

	public void clickMonthYearLabel() {
		monthyearLabel.click();
	}

	public String[] getMonthYear() {
		String monthYear = monthyearLabel.getText();
		String[] str = monthYear.split(" ");
		return str;
	}

	public void selectMonths(String month) throws Exception {

		Boolean flag = false;
		for (WebElement mont : months) {
			if (month.equalsIgnoreCase(mont.getText())) {
				mont.click();
				flag = true;
				break;
			}
		}
		if (!flag) {
			throw new Exception("Month is not matching or Wrong Month");
		}
	}

	public void clickCalendarPrvBtn() {
		calendarPreviousBtn.click();
	}

	public void clickCalendarNextBtn() {
		calendarNextBtn.click();
	}

	public void checkYearRange(int year) throws Exception {

		if (year >= 10000 && year>=1) {
			throw new Exception("Year is Incorrect");
		}

		while (true) {
			String years = yearsLabel.getText();
			String actualsYears[] = years.split(" – ");
			int firstYear = Integer.parseInt(actualsYears[0].trim());
			int secondYear = Integer.parseInt(actualsYears[1].trim());
	

			if (year >= firstYear && year <= secondYear) {
				return; 
			} else if (year < firstYear && year <= secondYear) {
				clickCalendarPrvBtn();

			} else if (year >= firstYear && year > secondYear) {
				clickCalendarNextBtn();
			}

		}
	}

	public void selectYear(int year) throws Exception {

		if (year >= 10000 && year>=1) {
			throw new Exception("Year is Incorrect");
		}
		for (WebElement aYear : allYears) {
			int actYear = Integer.parseInt(aYear.getText().trim());
			if (actYear == year) {
				aYear.click();
				break;
			}
		}

	}
}
