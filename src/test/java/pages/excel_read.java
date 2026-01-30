package pages;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class excel_read {
	  public static void main(String[] args) throws IOException {
	    	String prjpath=System.getProperty("user.dir");
	    	
	    	FileInputStream fis=new FileInputStream("/home/labuser/Desktop/sheet1.xlsx");
	    	XSSFWorkbook workbook=new XSSFWorkbook(fis);
	    	XSSFSheet sheet=workbook.getSheet("Sheet1");
	    	
	    	System.out.println(sheet.getLastRowNum());
	    	System.out.println(sheet.getRow(1).getCell(0).getNumericCellValue());
	    	System.out.println(sheet.getRow(1).getCell(1).getStringCellValue());
	    	sheet.createRow(1).createCell(2).setCellValue("Fail");
	    	
	    	FileOutputStream fout=new FileOutputStream("/home/labuser/Desktop/sheet1.xlsx");
	    	workbook.write(fout);
	    	workbook.close();
}
}