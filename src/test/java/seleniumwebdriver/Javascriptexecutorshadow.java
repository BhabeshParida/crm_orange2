package seleniumwebdriver;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.SearchContext;


public class Javascriptexecutorshadow {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.get("https://demoapps.qspiders.com/ui/shadow?sublist=0");
		driver.manage().window().maximize();

		Thread.sleep(2000);

		JavascriptExecutor js = (JavascriptExecutor) driver;
		
		Thread.sleep(2000);

		WebElement host = driver.findElement(By.xpath("//form/div[1]"));

		// shadowRoot is a property; the result is a SearchContext, not a WebElement
		SearchContext shadowRoot = (SearchContext) js.executeScript("return arguments[0].shadowRoot", host);

		WebElement username = shadowRoot.findElement(By.cssSelector("input[type='text']"));

		// Option 1: JS (set value and fire the input event)
		js.executeScript(
			"arguments[0].value='Divya'; arguments[0].dispatchEvent(new Event('input', { bubbles: true }));",
			username);

		// Option 2: plain Selenium (usually the most reliable)
		// username.sendKeys("Divya");

		Thread.sleep(2000);
		driver.quit();
	}
}