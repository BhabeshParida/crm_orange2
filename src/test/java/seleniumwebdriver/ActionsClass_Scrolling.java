package seleniumwebdriver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionsClass_Scrolling {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		driver.manage().window().maximize();
		
		WebElement wishlist=driver.findElement(By.linkText("Wishlist"));
		Actions action=new Actions(driver);
		
		action.scrollToElement(wishlist).perform();
		action.scrollByAmount(0, -500).perform();
		
		Thread.sleep(2000);
		driver.close();
	}

}
