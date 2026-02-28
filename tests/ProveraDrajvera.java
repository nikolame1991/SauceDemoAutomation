package tests;

import java.time.Duration;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import driver.DriverFactory;

public class ProveraDrajvera {

	@BeforeMethod
	public void setup() {
		DriverFactory.initDriver();
	}

	@Test
	public void proveriGoogleNaslov() {
		DriverFactory.getDriver().get("https://www.google.com");

		WebDriverWait wait = new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(10));
		wait.until(ExpectedConditions.titleContains("Google"));

		String naslovString = DriverFactory.getDriver().getTitle();
		// System.out.println("Naslov stranice je: " + naslovString);

		Assert.assertEquals(naslovString, "Google", "Greška: Naslov stranice nije ispravan!");

	}

	@AfterMethod
	public void tearDown() {
		DriverFactory.quitDriver();
	}
}
