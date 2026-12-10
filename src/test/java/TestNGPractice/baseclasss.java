package TestNGPractice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Listeners;

@Listeners(LisImp.class)
public class baseclasss {

	public WebDriver driver;

	@BeforeSuite(alwaysRun=true)
	public void BeforeSuite() {
		System.out.println("BS");
	}

	@BeforeClass(alwaysRun=true)
	public void BeforeClass(){
		System.out.println("BC");
	}

	@BeforeMethod(alwaysRun=true)
	public void BeforeMethod(){
		 driver = new ChromeDriver();
	     driver.manage().window().maximize();
		System.out.println("BM");
	}

	@AfterMethod(alwaysRun=true)
	public void AfterMethod() {
		  if (driver != null) {
	            driver.quit();
	        }
		System.out.println("AM");
	}

	@AfterClass(alwaysRun=true)
	public void AfterClass() {
		System.out.println("AC");
	}

	@AfterSuite(alwaysRun=true)
	public void AfterSuite(){
		System.out.println("AS");
	}
}