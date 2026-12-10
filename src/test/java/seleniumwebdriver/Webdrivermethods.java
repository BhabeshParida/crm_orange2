package seleniumwebdriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebDriver;

public class Webdrivermethods {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://www.saucedemo.com/");
		
		String title=driver.getTitle();
		System.out.println(title);
		
		String url=driver.getCurrentUrl();
		System.out.println(url);
		
		String handle=driver.getWindowHandle();
		System.out.println(handle);
		
		driver.navigate().to("https://practicetestautomation.com/practice-test-login");
		Thread.sleep(3000);
		
		driver.navigate().back();
		driver.navigate().forward();
		Thread.sleep(3000);
		
		
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
		driver.manage().window().minimize();
		Thread.sleep(3000);
		
		driver.quit();
		
	}

}
