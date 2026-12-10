import org.testng.annotations.Test;
import org.testng.xml.XmlTest;

public class read_data_from_xml {

	@Test
	public void sampletest(XmlTest test) {
		System.out.print("executed sample");
		String browser = test.getParameter("browser");
		String url = test.getParameter("url");
		System.out.println(browser);
		System.out.println(url);
		
	}
	
	
}
