package seleniumwebdriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElement_Methods {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://the-internet.herokuapp.com/login");
		
		driver.manage().window().maximize();
		
//		driver.findElement(By.id("userName")).sendKeys("DIVYA");
//		
//		Thread.sleep(3000);
//		
//		driver.findElement(By.xpath("//input[@type='text']")).clear();
//		
//		Thread.sleep(3000);
//		
//		driver.findElement(By.id("userName")).sendKeys("Divya");
//		
//		driver.findElement(By.xpath("(//input[@type='text']/../../../descendant::input)[2]")).sendKeys("abc@gmail.com");
//		
//		driver.findElement(By.xpath("(//input[@type='text']/../../../descendant::textarea)[1]")).sendKeys("12/3,2nd main, Jayanagar, Bangalore=560011");
//		
//		driver.findElement(By.xpath("(//input[@type='text']/../../../descendant::textarea)[2]")).sendKeys("12/3,2nd main, Jayanagar, Bangalore=560011");
//		
//		Thread.sleep(3000);
//		
//		driver.findElement(By.xpath("(//input[@type='text']/../../../descendant::textarea)[2]")).submit();
//		
//		Thread.sleep(3000);

		driver.findElement(By.name("username")).sendKeys("tomsmith");
		
		driver.findElement(By.name("password")).sendKeys("SuperSecretPassword!");
		
		driver.findElement(By.name("password")).submit();

		
		driver.quit();
	}

}
