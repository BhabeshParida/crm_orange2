

import org.testng.annotations.Test;

public class Read_data_from_cmd {

	@Test
	public void SeleniumTest(){
		
//	System.out.println("testng test");

		        String browser = System.getProperty("browser", "chrome");
		        String env = System.getProperty("env", "qa");

		        System.out.println("Browser: " + browser);
		        System.out.println("Env: " + env);
		
	}

}
