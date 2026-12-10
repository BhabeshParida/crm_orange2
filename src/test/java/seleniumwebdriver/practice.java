package seleniumwebdriver;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class practice {

	public static void main(String[] args) throws InterruptedException {
		
//		WebDriver driver=new ChromeDriver();
//		driver.get("https://the-internet.herokuapp.com/dropdown");
//		driver.manage().window().maximize();
//		
//		Select option=new Select(driver.findElement(By.id("dropdown")));
//		option.selectByVisibleText("Option 1");
//		Thread.sleep(5000);
//		
//		option.selectByIndex(2);
//		Thread.sleep(3000);
//		
//		option.selectByValue("1");
//		Thread.sleep(3000);
//		
//		System.out.println(option.getFirstSelectedOption().getText());
//		
//		List<WebElement> options = option.getOptions();
//		
//		for(WebElement i:options) {
//			String text=i.getText();
//			System.out.println(text);
//		}
//		
//		driver.quit();
		
		
//		WebDriver driver=new ChromeDriver();
//		driver.get("file:///C:/Users/Mahesh/Downloads/multiselect.html");
//		driver.manage().window().maximize();
//		
//		WebElement multipledrop=driver.findElement(By.id("skills"));
//		Select option=new Select(multipledrop);
//		
//		System.out.println(option.isMultiple());
//		option.selectByVisibleText("Java");
//		option.selectByValue("testng");
//		option.selectByIndex(4);
//		Thread.sleep(3000);
//		
//		List<WebElement> selected = option.getAllSelectedOptions();
//		for(WebElement i:selected) {
//			
//			System.out.println(i.getText());
//		}
//		Thread.sleep(3000);
//		System.out.println("size="+selected.size());
//		Thread.sleep(3000);
//		option.deselectByVisibleText("TestNG");
//		Thread.sleep(3000);
//		option.deselectAll();
//		Thread.sleep(3000);
//		List<WebElement> selected2 = option.getAllSelectedOptions();
//		System.out.println("size="+selected2.size());
//		driver.quit();
		
		WebDriver driver=new ChromeDriver();
		driver.get("file:///C:/Users/Mahesh/Downloads/actions_demo.html");
		driver.manage().window().maximize();
		
		
		WebElement hover=driver.findElement(By.xpath("//div[@id='hoverBox']"));
		Actions action=new Actions(driver);
		action.moveToElement(hover).perform();
		Thread.sleep(3000);
		
		action.moveToElement(driver.findElement(By.xpath("//a[@id='menuSettings']"))).click().perform();
		
		Thread.sleep(3000);
		
		action.doubleClick(driver.findElement(By.id("doubleBtn"))).perform();
		
		Thread.sleep(2000);
		
		action.contextClick(driver.findElement(By.id("rightBox"))).perform();
		Thread.sleep(1000);
		action.moveToElement(driver.findElement(By.id("ctxPaste"))).click().perform();
		Thread.sleep(1000);
		
		action.dragAndDrop(driver.findElement(By.id("draggable")), driver.findElement(By.id("dropzone"))).perform();
		Thread.sleep(1000);
		
		action.scrollToElement(driver.findElement(By.id("log"))).perform();
		
		action.clickAndHold(driver.findElement(By.id("holdBtn"))).perform();
		Thread.sleep(2000);
		action.release(driver.findElement(By.id("holdBtn"))).perform();
		Thread.sleep(1000);
		
		String result=driver.findElement(By.id("holdResult")).getText();
		System.out.println(result);
		driver.quit();
		
		
		
	}

}
