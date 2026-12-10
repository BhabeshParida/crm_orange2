import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class Read_data_based_on_conditions {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		String data1="";
		String data2="";
		String data3="";
		String	expectedtestID="TC_01";
		FileInputStream fis=new FileInputStream("C:\\Users\\Mahesh\\OneDrive\\Desktop\\excel_data\\Book1.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		Sheet sh=wb.getSheet("org");
		
		for(int i=1;i<=sh.getLastRowNum();i++) {
			String data="";
			try {
			data=sh.getRow(i).getCell(0).toString();
			if(data.equals(expectedtestID)) {
				data1=sh.getRow(i).getCell(1).toString();
				data2=sh.getRow(i).getCell(2).toString();
				data3=sh.getRow(i).getCell(3).toString();
			}
			}catch(Exception e) {}
		}
		
		System.out.println(data1+" "+data2+" "+data3);
		
		
		
	}

}
