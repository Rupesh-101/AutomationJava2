package exceloperations;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
//import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
public class WriteOperation {

	public static void main(String[] args) throws IOException {
		
		
		

		
		FileInputStream Excel = new FileInputStream("C:\\Users\\intel\\Desktop\\Automationclass\\AutomationTesting\\src\\exceloperations\\Exceloperation.xlsx");
		
		XSSFWorkbook Excelworkbook=new XSSFWorkbook(Excel);
		
		
		
		XSSFSheet Excelsheet=Excelworkbook.createSheet("Sheet3");
		
		XSSFRow Excelrow=Excelsheet.createRow(10);
		
		
		XSSFCell Excelcell=Excelrow.createCell(11);
		
		Excelcell.setCellValue("Finally");
		
		FileOutputStream Excelwirte=new FileOutputStream("C:\\Users\\intel\\Desktop\\Automationclass\\AutomationTesting\\src\\exceloperations\\Exceloperation.xlsx");

		Excelworkbook.write(Excelwirte);
	}

}
