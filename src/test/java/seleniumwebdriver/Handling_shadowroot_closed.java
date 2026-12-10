package seleniumwebdriver;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Handling_shadowroot_closed {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://demoapps.qspiders.com/ui/shadow/closed?sublist=1");
		driver.manage().window().maximize();
		
		Thread.sleep(2000);
		
		WebElement login = driver.findElement(By.xpath("//h1[contains(text(),'Login')]"));
		login.click();
		Actions action=new Actions(driver);
		
		action.sendKeys(Keys.TAB).perform();
		action.sendKeys("Divya").perform();
		
		Thread.sleep(2000);

		action.sendKeys(Keys.TAB).perform();
		action.sendKeys("Sarode").perform();
		
		
		
	}
	

}
