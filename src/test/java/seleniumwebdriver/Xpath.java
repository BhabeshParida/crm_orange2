package seleniumwebdriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

public class Xpath {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.saucedemo.com/");
		
		driver.manage().window().maximize();
		
		Boolean result=driver.findElement(By.xpath("//div[text()='Swag Labs']")).isDisplayed();
		Boolean result2=driver.findElement(By.xpath("//div[contains(text(),'Swag Labs')]")).isDisplayed();
		
		if(result==result2) {
			System.out.println("pass");
		}
		
		driver.findElement(By.xpath("//input[@name='user-name']")).sendKeys("standard_user");
		
		driver.findElement(By.xpath("//input[contains(@id,'pass')]")).sendKeys("secret_sauce");
		
		driver.findElement(By.xpath("//input[@value='Login']")).click();
		
		Thread.sleep(3000);
		
		
		//Xpath by surrounding
		
		driver.findElement(By.xpath("//div[contains(text(),'Sauce Labs Bike Light')]/../../..//button[@name='add-to-cart-sauce-labs-bike-light']")).click();
		
		
		
		//(//div[@class='inventory_item_price'])[1]
		driver.findElement(RelativeLocator.with(By.tagName("button"))
		        .toRightOf(By.xpath("(//div[@class='inventory_item_price'])[1]"))).click();		
		
		Thread.sleep(3000);

		driver.quit();
		
	}

}
