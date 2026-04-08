package com.comcast.crm.basetest;

import java.sql.SQLException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.testng.annotations.AfterClass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Parameters;

//import com.aventstack.extentreports.ExtentReports;
//import com.aventstack.extentreports.ExtentTest;
//import com.aventstack.extentreports.reporter.ExtentSparkReporter;
//import com.aventstack.extentreports.reporter.configuration.Theme;
import com.comcast.crm.generic.fileUtility.ExcelUtility;
import com.comcast.crm.generic.fileUtility.FileUtility;
import com.comcast.crm.objectRepository.HomePage;
//import com.comcast.crm.objectRepository.HomePage;
import com.comcast.crm.objectRepository.Login;
import com.comcast.crm.objectRepository.WelcomePage;
import com.crm.generic.databaseUtility.DatabaseUtility;
import com.crm.generic.webdriverUtility.JavaUtility;
import com.crm.generic.webdriverUtility.UtilityClassObject;
import com.crm.generic.webdriverUtility.WebdriverUtility;

public class BaseClass {
	// create object
	public DatabaseUtility dlib = new DatabaseUtility();
	public FileUtility fLib = new FileUtility();
	public ExcelUtility elib = new ExcelUtility();
	public JavaUtility jlib = new JavaUtility();
	public WebdriverUtility wlib = new WebdriverUtility();
	public WebDriver driver = null;
	public static WebDriver sdriver = null;

	@BeforeClass
	public void configBC() throws Throwable {

		ChromeOptions options = new ChromeOptions();
		// Disable cookies
		Map<String, Object> prefs = new HashMap<>();
		prefs.put("profile.default_content_setting_values.cookies", 2); // 2 = block

		options.setExperimentalOption("prefs", prefs);

		driver = new ChromeDriver(options);

		System.out.println("launch browser");
		String BROWSER = fLib.getDataFromPropertiesFile("browser");

		if (BROWSER.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
		} else if (BROWSER.equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver();
		} else if (BROWSER.equalsIgnoreCase("edge")) {
			driver = new EdgeDriver();
		} else {
			driver = new ChromeDriver();
		}
		sdriver = driver;
		UtilityClassObject.setDriver(driver);

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		wlib.waitForPageToLoad(driver);

	}

	@BeforeMethod
	public void configBM() throws Throwable {
		System.out.println("enter url");
		String URL = fLib.getDataFromPropertiesFile("url");
		String emailId = fLib.getDataFromPropertiesFile("email");
		driver.get(URL);

		driver.manage().deleteAllCookies();

		Login lp = new Login(driver);
		lp.clickLoginBtn();
		WelcomePage wp = new WelcomePage(driver);
		wp.emailEnter(emailId);
		wp.ClickContinueBtn();

	}
	/*
	 * @AfterMethod public void configAM() { System.out.println("logout"); HomePage
	 * hp = new HomePage(driver);
	 * 
	 * hp.logoutButton(); }
	 */

}
