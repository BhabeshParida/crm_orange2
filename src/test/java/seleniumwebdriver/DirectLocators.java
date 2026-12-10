package seleniumwebdriver;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DirectLocators {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://www.saucedemo.com/");
		
		driver.manage().window().maximize();
		
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
		
		driver.findElement(By.id("login-button")).click();
		
		Thread.sleep(3000);
		
		String Url=driver.getCurrentUrl();
		
		if(Url.equals("https://www.saucedemo.com/inventory.html")) {
			System.out.println("Login successful");
		}
		else {
			System.out.println("login failed");
		}
		
		List<WebElement> items=driver.findElements(By.className("inventory_item_name"));
		
		if(items.size()==6) {
			
			System.out.println("6 products found");
		}
		
		driver.findElement(By.linkText("Sauce Labs Backpack")).click();
		
		Thread.sleep(3000);
		
		driver.findElement(By.id("add-to-cart")).click();
		
		String badge=driver.findElement(By.className("shopping_cart_badge")).getText();
		
		if(badge.equals("1")) {
			System.out.println("badge shows 1");
		}
		
		else {
			System.out.println("badge doesnt show 1");
		}
		
		driver.findElement(By.className("shopping_cart_link")).click();
		
		Thread.sleep(3000);
		
		driver.findElement(By.name("checkout")).click();
		
		driver.findElement(By.name("firstName")).sendKeys("Divya");
		
		
		driver.findElement(By.name("lastName")).sendKeys("Sarode");
		
		driver.findElement(By.name("postalCode")).sendKeys("560030");
		
		
		driver.findElement(By.name("continue")).click();
		
		WebElement twitter = driver.findElement(By.partialLinkText("X"));
		if (twitter.isDisplayed()) {
			System.out.println("Twitter footer link found");
		}
 
		// ---------- FINISH : id ----------
		driver.findElement(By.id("finish")).click();
		
		String text =driver.findElement(By.className("complete-header")).getText();
		
		if(text.equals("Thank you for your order!")) {
			System.out.println("success");
		}
		
		
		
		
		driver.quit();

		
		
	}

}
