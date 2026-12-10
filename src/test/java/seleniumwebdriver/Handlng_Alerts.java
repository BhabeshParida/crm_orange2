package seleniumwebdriver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Handlng_Alerts {

	public static void main(String[] args) throws InterruptedException {
		
		ChromeOptions options=new ChromeOptions();
		options.addArguments("--dismiss-notifications");
		
		
		
		WebDriver driver=new ChromeDriver(options);
		driver.get("file:///C:/Users/Mahesh/Downloads/alerts.html");
		driver.manage().window().maximize();
		
		driver.findElement(By.id("alertBtn")).click();
		Thread.sleep(2000);
		driver.switchTo().alert().accept();
		
		driver.findElement(By.id("confirmBtn")).click();
		Thread.sleep(2000);
		driver.switchTo().alert().dismiss();
		Thread.sleep(2000);
		
		driver.findElement(By.id("promptBtn")).click();
		Thread.sleep(2000);
		driver.switchTo().alert().sendKeys("Divya");
		Thread.sleep(2000);
		
		driver.quit();
		

	}

}
