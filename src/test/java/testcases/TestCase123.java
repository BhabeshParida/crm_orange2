package testcases;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class TestCase123 {
@Test
public void test() {
	WebDriver driver = new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.manage().window().maximize();
	driver.get("https://github.com/");
	System.out.println("Changes from Bhabesh");
	driver.quit();
	System.out.println("we found one conflict by adding extra lines of code");
}
}
