package GenericUtility;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import ObjectRepository.HomePage;
import ObjectRepository.Loginpage;

//import objectrepository.HomePage;
//import objectrepository.Loginpage;
//import objectrepository.RegisterPage;
//import objectrepository.Welcomepage;

public class BaseClass {
	public static ExtentReports ereport; // Made as static because the report should generate only once all across the
											// project
	public Javautility jutil = new Javautility(); // for time stamp in 13 code line
	public WebDriverutility wutil = new WebDriverutility();
	public Fileutility futil = new Fileutility();
	public ExcelUtility Eutil = new ExcelUtility();
	public static ExtentTest test;
	public static WebDriver driver;

	@BeforeSuite
	public void reportConfig() {

		ExtentSparkReporter spark = new ExtentSparkReporter(
				"./HTML_Reports/ExtentReport_" + jutil.getSystemTime() + ".html");
		ereport = new ExtentReports(); // before it was ExtentReports ereport =new ExtentReports();
		// above line is like below
		// int a;
		// public void caalls{
		// a=10;
		ereport.attachReporter(spark);
	}

	@BeforeClass
	public void openBrowser() throws IOException {

		driver = new ChromeDriver();
		wutil.maximize(driver);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get(futil.getDataFromProperty("url"));

	}

	@BeforeMethod
	public void login() throws IOException, InterruptedException {

		Loginpage lp = new Loginpage(driver);
		lp.getVtigerUN().sendKeys(futil.getDataFromProperty("UserName"));
		lp.getVtigerpassword().sendKeys(futil.getDataFromProperty("password"));
		lp.getVtigerSB().click();
		Thread.sleep(3000);

		// Welcomepage wp=new Welcomepage(driver);
		// wp.getVtigercontacts().click();
		// wp.getLoginLink().click();
		// wp.getRegisterLink().click();

		// Loginpage lp=new Loginpage(driver);
		// lp.getEmailTextfield().sendKeys(futil.getDataFromProperty("email"));
		// lp.getPassword().sendKeys(futil.getDataFromProperty("password"));
		// -lp.getLoginbutton().click();

	}

	@AfterMethod
	public void logout() {

		// HomePage hp=new HomePage(driver);
		// hp.getLogoutLink().click();

		HomePage hp = new HomePage(driver);
		wutil.mouseHover(driver, hp.getProfileicon());
		hp.getSignout().click();
	}

	@AfterClass
	public void closeBrowser() {

		driver.quit();
	}

	@AfterSuite

	public void reportBackup() {
		ereport.flush();
	}

}
