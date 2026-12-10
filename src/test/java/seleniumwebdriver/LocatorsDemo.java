package seleniumwebdriver;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorsDemo {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		
		driver.manage().window().maximize();
		
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		
		driver.findElement(By.name("password")).sendKeys("secret_sauce");
		
		driver.findElement(By.id("login-button")).click();
		
		boolean a=driver.getCurrentUrl().contains("inventory.html");
		
		if (a==true) {
			System.out.print("logged in successfully");
			
		}
		else {
			System.out.println("login failed");
		}
		
		Thread.sleep(3000);
		
		
		List<WebElement> images=driver.findElements(By.tagName("img"));
		
		if(images.size()>0) {
			System.out.println("images found");
		}
		else {
			System.out.println("images not found");
		}
		
		String heading = driver.findElement(By.className("title")).getText();

		if (heading.equals("Products")) {
		    System.out.println("text same");
		} else {
		    System.out.println("not same");
		}
		
		driver.quit();
	}

}
