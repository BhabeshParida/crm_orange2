package seleniumwebdriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CSSSelector {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://www.saucedemo.com/");
		
		driver.manage().window().maximize();
		
		driver.findElement(By.cssSelector("input[type='text']")).sendKeys("standard_user");
		
		driver.findElement(By.cssSelector("input[type='password']")).sendKeys("secret_sauce");
		
		driver.findElement(By.cssSelector("#login-button")).click();
		
		Thread.sleep(3000);
		
		driver.quit();
		
		
	}

}
