package seleniumwebdriver;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class javscriptexecutorscollandadvanced {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://demoapps.qspiders.com/ui/scroll/newTabVertical");
		driver.manage().window().maximize();
		
		Thread.sleep(2000);
		
		JavascriptExecutor js=(JavascriptExecutor)driver;
		
		js.executeScript("window.scrollTo(0,2000);");
		
		Thread.sleep(2000);
		
		WebElement site=driver.findElement(By.xpath("//h1[text()='1.Accessing the Site']"));
		
		js.executeScript("arguments[0].scrollIntoView(true);", site);
		
		Thread.sleep(2000);
		
		driver.quit();
	}

}
