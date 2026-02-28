package tests;

import java.time.Duration;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import driver.DriverFactory;
import pages.GooglePage;

public class testes {

	@BeforeMethod
	public void setup() {
		DriverFactory.initDriver();
	}

	@Test
	public void testPretrageAutomobila() {
		// DriverFactory.getDriver().get("https://www.google.com");

		// GooglePage google = new GooglePage(DriverFactory.getDriver());

		// google.unesiTerminPretrage("Polovni automobili");

		// google.klikniNaPretragu();

		// System.out.println("Stvarni naslov je: " +
		// DriverFactory.getDriver().getTitle());

		// Assert.assertTrue(DriverFactory.getDriver().getTitle().contains("Polovni
		// automobili"));
		// Assert.assertTrue(DriverFactory.getDriver().getTitle().toLowerCase().contains("automobili"),
		// "Naslov ne sadrži očekivanu reč!");

		// WebDriverWait wait = new WebDriverWait(DriverFactory.getDriver(),
		// Duration.ofSeconds(10));
		// wait.until(ExpectedConditions.titleContains("automobili"));

		// String stvarniNaslov = DriverFactory.getDriver().getTitle().toLowerCase();
		// System.out.println("Stvarni naslov je: " + stvarniNaslov);

		// Assert.assertTrue(stvarniNaslov.contains("automobili"));

		DriverFactory.getDriver().get("https://www.google.com");
		GooglePage google = new GooglePage(DriverFactory.getDriver());

		// 1. Kucamo i šaljemo Enter (kroz izmenjenu metodu gore)
		google.unesiTerminPretrage("Polovni automobili");

		// 2. Čekamo da se URL promeni - to je nekad brže od naslova
		WebDriverWait wait = new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(10));
		wait.until(ExpectedConditions.urlContains("search"));

		// 3. Provera (Assert) - sad će proći jer je URL sigurno promenjen
		String naslov = DriverFactory.getDriver().getTitle().toLowerCase();
		System.out.println("Konačni naslov: " + naslov);
		Assert.assertTrue(naslov.contains("automobil"));
	}

	@AfterMethod
	public void tearDown() {
		DriverFactory.quitDriver();
	}
}