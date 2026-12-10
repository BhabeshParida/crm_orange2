package TestNGPractice;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ConfigAnnotations {
	
	@BeforeClass
	public void BC() {
		System.out.println("Before class");
	}
	@BeforeMethod
	public void BM() {
		System.out.println("Before method");
	}
	@AfterMethod
	public void AM() {
		System.out.println("After method");
	}
	@Test
	public void CCTest() {
		System.out.println("CC test");
	}
	@AfterClass
	public void AC() {
		System.out.println("After class");
	}
}
