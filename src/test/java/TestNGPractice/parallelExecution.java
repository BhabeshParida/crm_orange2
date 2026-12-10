package TestNGPractice;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
public class parallelExecution {
		@Test
	  	@Parameters({"browser"})
	  	
	    public void validLogin(String browser) throws InterruptedException {

	        WebDriver driver=null;
	        if(browser.equals("chrome")) {
	        	driver=new ChromeDriver();
	        }else if(browser.equals("firefox")) {
	        	driver=new FirefoxDriver();
	        }else {
	            throw new IllegalArgumentException("Invalid browser: " + browser);
	        }
	        driver.get("https://the-internet.herokuapp.com/tables");
	        driver.manage().window().maximize();
	        System.out.println("Browser: " + browser);
	        driver.quit();
	    }
	}

