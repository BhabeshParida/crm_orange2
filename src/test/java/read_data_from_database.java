//import java.sql.Connection;
//import java.sql.DriverManager;
//import java.sql.ResultSet;
//import java.sql.SQLException;
//import java.sql.Statement;
//import java.time.Duration;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//
//import com.mysql.jdbc.Driver;
//
//public class read_data_from_database {
//
//	public static void main(String[] args) {
//		Driver driverRef;
//		try {
//			driverRef = new Driver();
//			DriverManager.registerDriver(driverRef);
//			
//			Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/webshop_test");
//			Statement stat=conn.createStatement();
//			ResultSet resultset=stat.executeQuery("select * from login_data");
//			resultset.next();
//			String un=resultset.getString(2);
//			String pswd=resultset.getString(3);
//			
//			WebDriver driver=new ChromeDriver();
//			driver.get("https://demowebshop.tricentis.com/");
//			driver.manage().window().maximize();
//			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//			
//			driver.findElement(By.className("ico-login")).click();
//			driver.findElement(By.id("Email")).sendKeys(un);
//			driver.findElement(By.id("Password")).sendKeys(pswd);
//			driver.findElement(By.xpath("//input[@value='Log in']")).click();
//			
//			String username=driver.findElement(By.linkText(un)).getText();
//			if(username.equals(un)) {
//				System.out.println("pass");
//			}
//			
//		} catch (SQLException e) {}
//	
//		
//
//	}
//
//}

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class read_data_from_database {

	public static void main(String[] args) {
		String un = null;
		String pswd = null;

		try (Connection conn = DriverManager.getConnection(
				"jdbc:mysql://localhost:3306/webshop_test", "root", "root");
			 Statement stat = conn.createStatement();
			 ResultSet resultset = stat.executeQuery("select * from login_data")) {

			if (resultset.next()) {
				un = resultset.getString(2);
				pswd = resultset.getString(3);
			}
		} catch (SQLException e) {
		}

		// 2. Use the data in the UI test
		WebDriver driver = new ChromeDriver();
		try {
			driver.get("https://demowebshop.tricentis.com/");
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

			driver.findElement(By.className("ico-login")).click();
			driver.findElement(By.id("Email")).sendKeys(un);
			driver.findElement(By.id("Password")).sendKeys(pswd);
			driver.findElement(By.xpath("//input[@value='Log in']")).click();

			String username = driver.findElement(By.linkText(un)).getText();
			if (username.equals(un)) {
				System.out.println("pass");
			} else {
				System.out.println("fail");
			}
		} finally {
			driver.quit();
		}
	}
}
