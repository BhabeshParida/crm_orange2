package TestNGPractice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class dataProviderRealTime {
	
	@Test(dataProvider="getData")
	public void findPrice(String brand, String product) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']")).sendKeys(brand,Keys.ENTER);
		
		
		String price=driver.findElement(By.xpath("//span[.='"+product+"']/ancestor::div[@class='a-section a-spacing-small a-spacing-top-"
				+ "small']/descendant::span[@class='a-price-whole']")).getText();
		
		System.out.println(brand+" "+product+" "+price); 
		
		driver.quit();
		
	}
	@DataProvider
	public Object getData() {
		Object[][] obAr=new Object[3][2];
		obAr[0][0]="Samsung";
		obAr[0][1]="Galaxy F07 (Green, 64 GB) (4 GB RAM)";
		
		obAr[1][0]="Samsung";
		obAr[1][1]="Galaxy A17 5G, 8GB RAM, 128GB, Gray";
		
		
		obAr[2][0]="Samsung";
		obAr[2][1]="Galaxy A56 5G Mobile (Awesome Violet Glow, 8GB, 256GB) | Segment Most Complete Triple Camera | 50MP | AI Editing | 4nm Processor "
				+ "| sAMOLED | 5000mAh | Gorilla Glass Victus+| Knox Security";
		
		return obAr;
		
	}
}
