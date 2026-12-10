package seleniumwebdriver;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class javascriptexecutorassignment {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://demoapps.qspiders.com/ui");
		driver.manage().window().maximize();
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		JavascriptExecutor js=(JavascriptExecutor)driver;
		
		Thread.sleep(3000);
		
		WebElement button=driver.findElement(By.xpath("//section[text()='Button']"));
		
		js.executeScript("arguments[0].click();", button);
		
		Thread.sleep(3000);
		
		WebElement textfield=driver.findElement(By.xpath("//section[text()='Text Field']"));
		
		js.executeScript("arguments[0].click();", textfield);
		
		Thread.sleep(3000);
		
		WebElement name=driver.findElement(By.xpath("//input[@id='name']"));
		
		js.executeScript("arguments[0].value='Divya';", name);
		
		driver.quit();

	}

}
