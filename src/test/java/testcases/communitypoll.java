package testcases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class communitypoll {
	
	@Test
	public void pollselect(){
		WebDriver driver=new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.findElement(By.id("pollanswers-1")).click();
		boolean poll=driver.findElement(By.id("pollanswers-1")).isSelected();
		Reporter.log("Poll selected: " + poll, true);
		
		driver.quit();
		
	}

}
