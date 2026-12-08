package allanotationtestng;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelData {

	public void readData() throws IOException
	{
		FileInputStream fileinput=new FileInputStream("file");
		XSSFWorkbook workbook=new XSSFWorkbook(fileinput);
		XSSFSheet sheet=workbook.getSheetAt(1);
		int row=sheet.getLastRowNum();
		int cell=sheet.getRow(1).getLastCellNum();
		XSSFRow row1=sheet.getRow(1);
		String cells=row1.getCell(1).toString();
		
		
	}
}
