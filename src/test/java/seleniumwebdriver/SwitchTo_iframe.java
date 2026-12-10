package seleniumwebdriver;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class SwitchTo_iframe {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.get("file:///C:/Users/Mahesh/Downloads/iframe-demo/index.html");
		driver.manage().window().maximize();
		
		driver.switchTo().frame("loginFrame");
		driver.findElement(By.id("username")).sendKeys("divya@gmail.com");
		driver.findElement(By.id("password")).sendKeys("123456");
		Thread.sleep(2000);
		driver.findElement(By.id("loginBtn")).click();
		
		Thread.sleep(2000);
		String msg=driver.findElement(By.id("loginMsg")).getText();
		System.out.println(msg);
		
		Thread.sleep(2000);
		
		driver.switchTo().defaultContent();
		
		driver.findElement(By.id("mainInput")).sendKeys("Main frame");
		driver.findElement(By.id("mainBtn")).click();
		System.out.println(driver.findElement(By.id("mainMsg")).getText());
		
		Thread.sleep(2000);
		
		List<WebElement> iframes = driver.findElements(By.tagName("iframe"));
		int count = iframes.size();
		System.out.println(count);
		
		for(WebElement frame:iframes) {
			driver.switchTo().frame(frame);
			String name=driver.findElement(By.tagName("h3")).getText();
			System.out.println(name);
			driver.switchTo().defaultContent();
		}
		
		Actions action=new Actions(driver);
		action.scrollToElement(driver.findElement(By.xpath("(//iframe)[3]"))).perform();
		
		driver.switchTo().frame("outerFrame").switchTo().frame("innerFrame");
		driver.findElement(By.id("agree")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("innerBtn")).click();
		Thread.sleep(2000);
		
		driver.quit();
		

	}

}
