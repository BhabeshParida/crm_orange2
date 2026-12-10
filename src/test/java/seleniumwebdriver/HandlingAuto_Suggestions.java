package seleniumwebdriver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingAuto_Suggestions {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		driver.manage().window().maximize();
		
		driver.findElement(By.id("small-searchterms")).sendKeys("compu");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[@id='ui-id-3']")).click();
		driver.close();
		
	}

}
