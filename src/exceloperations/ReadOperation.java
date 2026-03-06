package exceloperations;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadOperation {

	public static void main(String[] args) throws IOException {
		
		
		FileInputStream Excel=new FileInputStream("C:\\Users\\intel\\Desktop\\Automationclass\\AutomationTesting\\src\\exceloperations\\Exceloperation.xlsx");
		
		XSSFWorkbook Excelworkbook=new XSSFWorkbook(Excel);
		
		XSSFSheet Excelsheet=Excelworkbook.getSheet("Sheet3");
		
		XSSFRow Excelrow= Excelsheet.getRow(0);
		
		
		XSSFCell Excelcell=Excelrow.getCell(0);
		
		
		String Excelcellvalue= Excelcell.getStringCellValue();
		System.out.println(Excelcellvalue);
		
		
		
		
		
		
		
		
		
		
			
		
	}

}
 