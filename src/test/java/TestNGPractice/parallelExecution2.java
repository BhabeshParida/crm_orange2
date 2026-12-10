package TestNGPractice;

import org.testng.annotations.Test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class parallelExecution2 {
	  @Test
	    public void verifyDashboard() throws InterruptedException {

		    WebDriver driver = new ChromeDriver();

	        driver.get("https://the-internet.herokuapp.com/tables");

	       Thread.sleep(3000);
	       driver.quit();
	    }

	    @Test
	    public void verifyPIMMenu() {

	       
	        WebDriver driver = new ChromeDriver();

	        driver.get("https://the-internet.herokuapp.com/tables");

	        driver.manage().window().maximize();

	       

	        driver.quit();

	   
		
	}
}
