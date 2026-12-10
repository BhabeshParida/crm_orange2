package seleniumwebdriver;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingMultipleElements {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://www.saucedemo.com/");
		
//		driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']")).sendKeys("iphone 17 pro");
//		
//		driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']")).submit();
//		
//		String heading=driver.findElement(By.tagName("h2")).getText();
//		
//		if(heading.equals("Results")) {
//			System.out.println("sucess");
//		}
//		
//		List<WebElement> elements=driver.findElements(By.xpath("//input[@name='submit.addToCart']"));
//		
//		for(WebElement i:elements) {
//			i.click();
//		}
//		
//		Thread.sleep(3000);
//		
//		driver.findElement(By.xpath("(//a[@class='a-button-text'])[1]")).click();
//		
//		String result=driver.findElement(By.xpath("//span[@id='sc-subtotal-label-buybox']")).getText();
//		
//		System.out.print(result);
//		
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
		
		driver.findElement(By.id("login-button")).click();
		
		Thread.sleep(3000);
		
		List<WebElement> elements=driver.findElements(By.xpath("//button[@class='btn btn_primary btn_small btn_inventory ']"));
		
		for(WebElement i:elements) {
			i.click();
		}
		
		Thread.sleep(3000);
		
		String cart=driver.findElement(By.xpath("//span[@class='shopping_cart_badge']")).getText();
		
		System.out.println("Number of products added = "+cart);
		
		driver.quit();
		
	}

}
