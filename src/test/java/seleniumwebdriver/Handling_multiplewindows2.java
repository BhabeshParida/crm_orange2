package seleniumwebdriver;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Handling_multiplewindows2 {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		String parent = driver.getWindowHandle();
		
		driver.findElement(By.linkText("Facebook")).click();
		Thread.sleep(2000);
		Set<String> windows = driver.getWindowHandles();
		
		for(String window:windows) {
			driver.switchTo().window(window);
			Thread.sleep(2000);
			String title=driver.getTitle();
			
			if(title.equals("driver.getTitle()")) {
				driver.findElement(By.xpath("//input[@type='text']")).sendKeys("divya@gmail.com");
				Thread.sleep(3000);
				driver.close();
			}
		}
		
		driver.switchTo().window(parent);
		Thread.sleep(2000);
		driver.findElement(By.id("small-searchterms")).sendKeys("mobiles");
		driver.findElement(By.xpath("//input[@value='Search']"));
		
		
		driver.quit();
	}

}
