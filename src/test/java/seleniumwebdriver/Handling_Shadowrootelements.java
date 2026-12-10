package seleniumwebdriver;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Handling_Shadowrootelements {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://demoapps.qspiders.com/ui/shadow?sublist=0");
		driver.manage().window().maximize();
		
		Thread.sleep(2000);
		
		//identify the host
		SearchContext shadow_username = driver.findElement(By.xpath("//form/div[1]")).getShadowRoot();
		shadow_username.findElement(By.cssSelector("input[type='text']")).sendKeys("Divya");
		
		Thread.sleep(2000);
		
		SearchContext shadow_password = driver.findElement(By.xpath("//form/div[2]")).getShadowRoot();
		shadow_password.findElement(By.cssSelector("input[type='text']")).sendKeys("Sarode");
		
	}

}
