package TestNGPractice;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class dataProviderAnnotation {
	
	@Test(dataProvider="getData")
	public void createContactTest(String firstname,String lastname, String a) {
		System.out.println("Firstname:"+firstname+"   Lastname:"+lastname);
		
		
	}
	
	@DataProvider
	public Object[][] getData() {
		Object[][] objArr=new Object[3][2];
		objArr[0][0]="Divya";
		objArr[0][1]="Sarode";
		
		objArr[1][0]="Mahesh";
		objArr[1][1]="Kendole";
		
		objArr[2][0]="Rama";
		objArr[2][1]="Kendole";
		
		return objArr;
	}
}
////span[.='Galaxy F07 (Green, 64 GB) (4 GB RAM)']/ancestor::div[@class='a-section a-spacing-small a-spacing-top-small']/descendant::span[@class='a-price-whole']