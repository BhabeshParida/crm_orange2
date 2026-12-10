package seleniumwebdriver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionsClass_draganddrop {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/drag_and_drop");
		driver.manage().window().maximize();
		Actions actions=new Actions(driver);

		
//		WebElement source=driver.findElement(By.xpath("//*[@id=\"draggable\"]"));
//		WebElement target=driver.findElement(By.xpath("//*[@id=\"droppable\"]"));
//		Thread.sleep(1000);
//		actions.dragAndDrop(source, target).build().perform();
//		//actions.clickAndHold(source).moveToElement(target).release().perform();
//		Thread.sleep(3000);
//		//driver.close();
		WebElement BoxA=driver.findElement(By.id("column-a"));
		WebElement BoxB=driver.findElement(By.id("column-b"));
		
		//dragAndDrop()
		actions.dragAndDrop(BoxA, BoxB).perform();
		
		//clickAndHold()
		actions.clickAndHold(BoxA).moveToElement(BoxB).click().perform();
		Thread.sleep(2000);
		driver.close();
	}

}
