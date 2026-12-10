package seleniumwebdriver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Working_with_Select_Class {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://demowebshop.tricentis.com/");
		
		driver.manage().window().maximize();
		
		driver.findElement(By.linkText("Books")).click();
		
		Thread.sleep(3000);
		
		WebElement position=driver.findElement(By.id("products-orderby"));
		
		Select positionsel=new Select(position);
		
		positionsel.selectByValue("https://demowebshop.tricentis.com/books?orderby=10");
		
		Thread.sleep(3000);
		
		WebElement view=driver.findElement(By.id("products-viewmode"));
		
		Select viewsel=new Select(view);
		
		viewsel.selectByVisibleText("List");
		
		Thread.sleep(3000);
		
		WebElement display=driver.findElement(By.name("products-pagesize"));
		
		Select displaysel=new Select(display);
		
		displaysel.selectByIndex(2);
		
		Thread.sleep(1000);
		
		System.out.println(positionsel.isMultiple());
		
		positionsel.deselectByIndex(2);
		
		driver.close();
		
	}

}
