package practice_2;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.List;

import javax.net.ssl.HttpsURLConnection;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterClass;

public class LinksBroken {
	WebDriver driver;
	ChromeOptions option;

	@Test
	public void f() throws URISyntaxException, IOException {
		int nullLink = 0;
		int brokenLink = 0;
		int validLink = 0;
		List<WebElement> allLinks = driver.findElements(By.tagName("a"));

		for (WebElement linksElement : allLinks) {
			String link = linksElement.getAttribute("href");

			if (link == null || link.isEmpty()) {
				nullLink++;
				continue;
			}

			URI uri = new URI(link);
			URL url = uri.toURL();

			HttpURLConnection urlConnecct = (HttpURLConnection) url.openConnection();
			urlConnecct.connect();

			if (urlConnecct.getResponseCode() >= 400) {
				brokenLink++;
			} else
				validLink++;

		}
		System.out.println("Total Link:-->" + allLinks.size());
		System.out.println("Total Null Link:-->" + nullLink);
		System.out.println("Total Broken Link:-->" + brokenLink);
		System.out.println("Total Valid Link:-->" + validLink);

	}

	@BeforeClass
	public void beforeClass() {
		option = new ChromeOptions();
		option.addArguments("--headless");
		driver = new ChromeDriver(option);
		driver.get("https://testautomationpractice.blogspot.com/");
	}

	@AfterClass
	public void afterClass() {
		driver.close();
	}

}
