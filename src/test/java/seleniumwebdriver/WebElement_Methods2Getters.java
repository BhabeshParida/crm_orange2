package seleniumwebdriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver; 

public class WebElement_Methods2Getters {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.get("https://demoqa.com/text-box");

		WebElement name = driver.findElement(By.id("userName"));
		name.sendKeys("Divya");

		System.out.println("getAttribute:    " + name.getAttribute("id"));
		System.out.println("getDomAttribute: " + name.getDomAttribute("id"));
		System.out.println("getDomProperty:  " + name.getDomProperty("value"));
		
		System.out.println(name.getSize());
		
		driver.quit();


	}

}
