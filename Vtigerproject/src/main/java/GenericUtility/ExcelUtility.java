package GenericUtility;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.LocalDateTime;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {  //Excel utility is used to get the data from excel file
	
	public String getStringDataFromExcel(String SheetName, int rowIndex,int columnIndex) throws EncryptedDocumentException, IOException {
		
		FileInputStream fis=new FileInputStream("./src/test/resources/TestData/TestScriptData.xlsx");
		Workbook wb=WorkbookFactory.create(fis);//workbook is an interface so we need helper method called as WorkbookFactory
		return wb.getSheet(SheetName).getRow(rowIndex).getCell(columnIndex).getStringCellValue();
	}
	public boolean getBooleanDataFromExcel(String SheetName, int rowIndex,int columnIndex) throws EncryptedDocumentException, IOException {
			
			FileInputStream fis=new FileInputStream("./src/test/resources/TestData/TestScriptData.xlsx");
			Workbook wb=WorkbookFactory.create(fis);//workbook is an interface so we need helper method called as WorkbookFactory
			return wb.getSheet(SheetName).getRow(rowIndex).getCell(columnIndex).getBooleanCellValue();
	
	}
    public double getNumberDataFromExcel(String SheetName, int rowIndex,int columnIndex) throws EncryptedDocumentException, IOException {
		
		FileInputStream fis=new FileInputStream("./src/test/resources/TestData/TestScriptData.xlsx");
		Workbook wb=WorkbookFactory.create(fis);//workbook is an interface so we need helper method called as WorkbookFactory
		return wb.getSheet(SheetName).getRow(rowIndex).getCell(columnIndex).getNumericCellValue();
		
		
	}
public LocalDateTime getdateAndTimerDataFromExcel(String SheetName, int rowIndex,int columnIndex) throws EncryptedDocumentException, IOException {
		
		FileInputStream fis=new FileInputStream("./src/test/resources/TestData/TestScriptData.xlsx");
		Workbook wb=WorkbookFactory.create(fis);//workbook is an interface so we need helper method called as WorkbookFactory
		return wb.getSheet(SheetName).getRow(rowIndex).getCell(columnIndex).getLocalDateTimeCellValue();

}
}
