package GreenKart;



import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class DatePicker {

    private WebDriver driver;
    private WebDriverWait wait;

    public DatePicker(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Locators for React Calendar
    private By dateField = By.cssSelector("div.react-date-picker__inputGroup"); 

    private By monthYear =
            By.cssSelector(".react-calendar__navigation__label");

    private By nextArrow =
            By.cssSelector(".react-calendar__navigation__next-button");

    private By prevArrow =
            By.cssSelector(".react-calendar__navigation__prev-button");

    private By calendarDates =
            By.cssSelector(".react-calendar__tile abbr[aria-label]");


    public void selectDate(int day, int month, int year) {

        // Validate the requested date
        LocalDate expectedDate =
                LocalDate.of(year, month, day);

        YearMonth expectedMonth =
                YearMonth.from(expectedDate);

        // Open calendar
        wait.until(ExpectedConditions.elementToBeClickable(dateField))
                .click();

        // Wait until calendar is displayed
        wait.until(ExpectedConditions.visibilityOfElementLocated(monthYear));

        // Read currently displayed month and year
        String displayedText =
                driver.findElement(monthYear).getText().trim();

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("MMMM uuuu", Locale.ENGLISH);

        YearMonth actualMonth =
                YearMonth.parse(displayedText, formatter);

        // Navigate to expected month and year
        int navigationCount = 0;
        int maxNavigation = 1200;

        while (!actualMonth.equals(expectedMonth)) {

            if (navigationCount++ >= maxNavigation) {
                throw new RuntimeException(
                        "Unable to navigate to: " + expectedMonth);
            }

            String previousText = displayedText;

            if (expectedMonth.isAfter(actualMonth)) {

                wait.until(ExpectedConditions.elementToBeClickable(nextArrow))
                        .click();

            } else {

                wait.until(ExpectedConditions.elementToBeClickable(prevArrow))
                        .click();
            }

            // Wait for calendar header to update
            wait.until(driver -> {
                String newText = driver.findElement(monthYear)
                                       .getText().trim();

                return !newText.equals(previousText);
            });

            // Read updated month and year
            displayedText =
                    driver.findElement(monthYear).getText().trim();

            actualMonth =
                    YearMonth.parse(displayedText, formatter);
        }

        // Select exact date using its complete aria-label
        String ariaDate = expectedDate.format(
                DateTimeFormatter.ofPattern("d MMMM uuuu", Locale.ENGLISH));

        By expectedDateLocator = By.xpath(
                "//button[contains(@class,'react-calendar__tile')]"
                + "/abbr[@aria-label='" + ariaDate + "']/..");

        WebElement dateElement = wait.until(
                ExpectedConditions.elementToBeClickable(expectedDateLocator));

        dateElement.click();

        System.out.println("Selected Date: " + expectedDate);
    }
}

