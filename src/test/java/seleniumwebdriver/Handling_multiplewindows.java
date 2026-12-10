package seleniumwebdriver;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Handling_multiplewindows {

	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://demoqa.com/browser-windows");
		driver.manage().window().maximize();
		String parent=driver.getWindowHandle();
		System.out.println(parent);

		
		driver.findElement(By.xpath("//button[@id='windowButton']")).click();
		driver.findElement(By.xpath("//button[@id='windowButton']")).click();
		
		Set<String> windows = driver.getWindowHandles();
		
		for(String window:windows) {
			System.out.println(window);
			driver.switchTo().window(window);
			String title=driver.getTitle();
			System.out.println(title);
		}

		driver.switchTo().window(parent);
		

	}

}
