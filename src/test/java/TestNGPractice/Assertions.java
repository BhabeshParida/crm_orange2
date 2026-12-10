package TestNGPractice;

import org.openqa.selenium.By;

import org.testng.Assert;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;


public class Assertions extends baseclasss {
		
	@Test
	public void login() {
//		WebDriver driver=null;
//		driver=new ChromeDriver();
		SoftAssert sa=new SoftAssert();
		driver.get("https://www.saucedemo.com/");
		sa.assertEquals(driver.findElements(By.className("login_logo")).contains("Swag_Labs"), true,"login page not displayed");
		
		driver.manage().window().maximize();
		driver.findElement(By.id("user-name")).sendKeys("locked_out_user");
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
		driver.findElement(By.id("login-button")).click();
		sa.assertAll();
		Assert.assertEquals(driver.getCurrentUrl().contains("inventory.html"), true,"user is not logged in");
//		driver.quit();
		
	}
}
