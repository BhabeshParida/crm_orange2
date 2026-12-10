package practiceselenium;

import java.time.Duration;

import org.openqa.selenium.By;
//import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
//import org.openqa.selenium.interactions.Actions;

public class newprograms {

	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		Actions action=new Actions(driver);
		
		
		driver.findElement(By.xpath("//div[@class='q7ywiQ']/child::span")).click();
		driver.findElement(By.name("q")).sendKeys("shoes");
		driver.findElement(By.className("ZBdLcw")).click();
		
		WebElement tv=driver.findElement(By.xpath("(//*[local-name()='svg' and @width='4.7']/*[name()='path' and @class='NN45sZ'])[2]"));
		action.moveToElement(tv).perform();
		
		WebElement chimney=driver.findElement(By.xpath("//a[@title='Chimneys']"));
		action.moveToElement(chimney).click().perform();
		
		String output=driver.findElement(By.xpath("//div[text()='Oops! Something went wrong']")).getText();
		System.out.println("Msg displayed = " +output);
		
		driver.quit();
		
		
	}

}
