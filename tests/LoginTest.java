package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import driver.DriverFactory;
import pages.LoginPage;

public class LoginTest extends BaseTest {

	@Test
	public void uspesanLoginTest() {

		test = extent.createTest("Test 01: Uspešno logovanje na SauceDemo");

		DriverFactory.getDriver().get("https://www.saucedemo.com");

		test.info("Otvram sajt");

		LoginPage login = new LoginPage(DriverFactory.getDriver());

		login.unesiUsername("standard_user");

		login.unesiPassword("secret_sauce");

		login.klikniLoginDugme();

		test.info("Podaci uneti i dugme kliknuto");

		Assert.assertTrue(DriverFactory.getDriver().getCurrentUrl().contains("inventory.html"));
		test.pass("Test je uspesno zavrsen");
	}

	@Test
	public void neuspesanLoginTest() {
		DriverFactory.getDriver().get("https://www.saucedemo.com");
		LoginPage login = new LoginPage(DriverFactory.getDriver());

		login.unesiUsername("standard_user");

		login.unesiPassword("pogresna_lozinka_123");

		login.klikniLoginDugme();

		String poruka = login.dohvatiTekstGreske();
		// System.out.println("Poruka sa sajta je: " + poruka);

		Assert.assertTrue(poruka.contains("Username and password do not match"));
	}

}
