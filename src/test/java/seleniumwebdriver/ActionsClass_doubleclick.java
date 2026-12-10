package seleniumwebdriver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionsClass_doubleclick {

	public static void main(String[] args) throws InterruptedException {
			WebDriver driver=new ChromeDriver();
			driver.get("https://demo.guru99.com/test/simple_context_menu.html");
			driver.manage().window().maximize();

			
			//handling double click
			
//			WebElement btn=driver.findElement(By.xpath("//button[contains(text(),'Double')]"));
//			Actions actions=new Actions(driver);
//			actions.doubleClick(btn).perform();
//			Thread.sleep(2000);
			//driver.close();
			
			//handling right click
			WebElement rtbtn=driver.findElement(By.xpath("(//span[contains(text(),'right')])[1]"));
			Actions actions=new Actions(driver);
			actions.contextClick(rtbtn).perform();
			Thread.sleep(2000);
			
			
			
		}

}
