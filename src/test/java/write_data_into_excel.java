import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class write_data_into_excel {

	@SuppressWarnings("deprecation")
	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		
		FileInputStream fis=new FileInputStream("C:\\Users\\Mahesh\\OneDrive\\Desktop\\excel_data\\Book1.xlsx");
		
		Workbook wb=WorkbookFactory.create(fis);
		Sheet sh=wb.getSheet("org");
		
		Row row=sh.getRow(1);
		Cell cell=row.getCell(4);
		cell.setCellType(CellType.STRING);
		cell.setCellValue("PASS");
		
		FileOutputStream fos=new FileOutputStream("C:\\Users\\Mahesh\\OneDrive\\Desktop\\excel_data\\Book1.xlsx");
		wb.write(fos);
		wb.close();
		System.out.println("executed");

	}

}
