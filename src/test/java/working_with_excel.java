import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class working_with_excel {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {

		//getting the java object of the physical file
		FileInputStream fis=new FileInputStream("C:\\Users\\Mahesh\\OneDrive\\Desktop\\excel_data\\Book1.xlsx");
		
		//open workbook in read mode
		Workbook wb=WorkbookFactory.create(fis);
		
		//get the control of the specific sheet in the workbook
		Sheet sh = wb.getSheet("org");
		
		//get the control of the 1st row
		Row row = sh.getRow(1);
		
		//get the control of the 2nd column and read the string data
		Cell cell = row.getCell(2);
		
		String value = cell.getStringCellValue();
		System.out.println(value);
		
		//close the workbook
		wb.close();
		
		
		

	}

}
