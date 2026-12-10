package seleniumwebdriver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.interactions.WheelInput.ScrollOrigin;

public class ActionsClass_ScrollByOrigin {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.get("file:///C:/Users/Mahesh/Downloads/scroll_practice.html");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		Actions action=new Actions(driver);
		WebElement ele=driver.findElement(By.id("scrollBox"));
		
		ScrollOrigin origin=ScrollOrigin.fromElement(ele);
		action.scrollFromOrigin(origin, 0, 1000).perform();
		Thread.sleep(2000);
		
		WebElement hbox=driver.findElement(By.id("hScrollBox"));
		ScrollOrigin originh=ScrollOrigin.fromElement(hbox);
		action.scrollFromOrigin(originh, 1244, 0).perform();
		
		
		driver.close();
		
	}

}
