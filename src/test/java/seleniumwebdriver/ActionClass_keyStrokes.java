package seleniumwebdriver;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionClass_keyStrokes {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		driver.manage().window().maximize();
		
		Actions actions=new Actions(driver);
		WebElement search=driver.findElement(By.id("small-searchterms"));
		
		//sendKeys()
//		actions.moveToElement(search).click().sendKeys("Mobiles").perform();
//		
//		WebElement searchbtn=driver.findElement(By.xpath("//input[@value='Search']"));
//		actions.moveToElement(searchbtn).click().perform();
		
		//keyUp() and keyDown()
		actions.keyDown(Keys.SHIFT).sendKeys(search, "mobiles").keyUp(Keys.SHIFT).perform();
		WebElement searchbtn=driver.findElement(By.xpath("//input[@value='Search']"));
		actions.moveToElement(searchbtn).click().perform();
		
		driver.close();
	}

}
