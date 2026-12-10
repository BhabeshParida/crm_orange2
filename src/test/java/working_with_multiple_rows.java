import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;



public class working_with_multiple_rows {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		
		//getting the java object of the physical file
				FileInputStream fis=new FileInputStream("C:\\Users\\Mahesh\\OneDrive\\Desktop\\excel_data\\Book1.xlsx");
				
				//open workbook in read mode
				Workbook wb=WorkbookFactory.create(fis);
				
				//get the control of the specific sheet in the workbook
				Sheet sh = wb.getSheet("Sheet2");
				
//				for(int i=1;i<=sh.getLastRowNum();i++) {
//					
//					Row row = sh.getRow(i);
//					Cell cell1 = row.getCell(0);
//					Cell cell2 = row.getCell(1);
//					String brand=cell1.getStringCellValue();
//					String productname=cell2.getStringCellValue();
//					System.out.println(brand+" "+productname);
//				}
				
				for (int i=1;i<=sh.getLastRowNum();i++) {
					
					Row row=sh.getRow(i);
					for(int j=0;j<row.getLastCellNum();j++) {
						String value=row.getCell(j).getStringCellValue();
						System.out.print(value+" ");
					}	
					System.out.println();
				}
				
				//close the workbook
				wb.close();
			
	}

}
