package tests;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import driver.DriverFactory;

public class BaseTest {

	protected static ExtentReports extent;
	protected static ExtentTest test;

	@BeforeSuite
	public void setupReport() {
		ExtentSparkReporter spark = new ExtentSparkReporter("MojaAutomatizacija.html");
		extent = new ExtentReports();
		extent.attachReporter(spark);

		extent.setSystemInfo("Tester", "Nikola");
		extent.setSystemInfo("Environment", "QA - SauceDemo");
	}

	public String uslikajEkran(String imeSlike) throws IOException {
		TakesScreenshot ts = (TakesScreenshot) DriverFactory.getDriver();
		File source = ts.getScreenshotAs(OutputType.FILE);
		// Pravimo folder screenshots ako ne postoji
		String putanja = System.getProperty("user.dir") + "/screenshots/" + imeSlike + "_" + System.currentTimeMillis()
				+ ".png";
		File finalDestination = new File(putanja);
		org.openqa.selenium.io.FileHandler.copy(source, finalDestination);
		return putanja;
	}

	@BeforeMethod
	public void setup() {
		DriverFactory.initDriver();
	}

	@AfterMethod
	public void tearDown(ITestResult result) throws IOException {
		if (result.getStatus() == ITestResult.FAILURE) {
			test.fail("TEST JE PAO: " + result.getThrowable().getMessage());
			String putanja = uslikajEkran(result.getName());
			test.addScreenCaptureFromPath(putanja);
		}
		DriverFactory.quitDriver();
	}

	@AfterSuite
	public void flushReport() {
		extent.flush();
	}
}
