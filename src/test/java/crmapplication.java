import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class crmapplication {

	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.findElement(By.name("username")).sendKeys("Admin");
		driver.findElement(By.name("password")).sendKeys("admin123");
		
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		
		String JobTitle="QA";
		
		driver.findElement(By.xpath("//span[contains(@class,'oxd-text oxd-text--span oxd-main-menu-item--name') and .='Admin']")).click();
		driver.findElement(By.xpath("//span[contains(@class,'oxd-topbar-body-nav-tab-item') and .='Job ']")).click();
		driver.findElement(By.xpath("//a[contains(@class,'oxd-topbar-body-nav-tab-link') and .='Job Titles']")).click();
		driver.findElement(By.xpath("//button[contains(@type,'button') and .=' Add ']")).click();
		
		driver.findElement(By.xpath("//label[contains(@class,'oxd-label oxd-input-field-required') and .='Job Title']/"
				+ "ancestor::div[@class='oxd-form-row']//input")).sendKeys(JobTitle);
		
		driver.findElement(By.xpath("//label[contains(@class,'oxd-label') and .='Job Description']/"
				+ "ancestor::div[@class='oxd-form-row']//textarea")).sendKeys("Added by Divya");
		
		driver.findElement(By.xpath("//button[contains(@type,'submit') and .=' Save ']")).click();
		
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		String msg=wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//p[@class='oxd-text oxd-text--p oxd-text--toast-message oxd-toast-content-text']"))).getText();
		System.out.println(msg);
		
		driver.findElement(By.xpath("//div[contains(@class,'oxd-table-cell oxd-padding-cell') and .='"+JobTitle+"']"
				+ "/ancestor::div[@class='oxd-table-row oxd-table-row--with-border']/descendant::button[1]"));
		
		driver.quit();
	}

}
