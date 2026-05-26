package api.utilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtilities {
	public FileInputStream fis;
	public FileOutputStream fos;
	public XSSFWorkbook workbook;
	public XSSFSheet sheet;
	public XSSFRow row;
	public XSSFCell cell;
	public XSSFCellStyle style;
	String path;
	
	public ExcelUtilities(String path) {
		this.path = path ;
	}

	public int getRowCount(String sheetName) throws IOException {
		fis = new FileInputStream(path);
		workbook = new XSSFWorkbook(fis);
		sheet = workbook.getSheet(sheetName);
		
		//int rowCount = sheet.getLastRowNum();
		//int rowCount = sheet.getLastRowNum();
		int rowCount = sheet.getPhysicalNumberOfRows();
		
		workbook.close();
		fis.close();
		
		return rowCount ;
	}
	
	public int getCellCount(String sheetName, int rowNum) throws IOException {
		fis = new FileInputStream(path);
		workbook = new XSSFWorkbook(fis);
		
		sheet = workbook.getSheet(sheetName);
		row = sheet.getRow(rowNum);
		
		int cellCount = row.getLastCellNum();
		
		workbook.close();
		fis.close();
		
		return cellCount;				
	}
	
	public String getCellData(String sheetName, int rowNum, int colNum) throws IOException {
		fis = new FileInputStream(path);
		workbook = new XSSFWorkbook(fis);
		
		sheet = workbook.getSheet(sheetName);		
		row = sheet.getRow(rowNum);
		cell = row.getCell(colNum);
		
		DataFormatter formatter = new DataFormatter();
		String data;
		
		try {
			data = formatter.formatCellValue(cell);
			// Return the formatted value of cell as a String regardless 
		}
		catch(Exception e) {
			data="";
		}
		
		workbook.close();
		fis.close();
		
		return data;
	}
	
	public void setCellData(String sheetName, int rowNum, int colNum, String data ) throws IOException {
		File f = new File(path);
		if(!f.exists()) {
			fis = new FileInputStream(path);
			workbook = new XSSFWorkbook(fis);
			sheet = workbook.getSheet(sheetName);
			workbook.write(fos);
		}
		fis = new FileInputStream(path);
		workbook = new XSSFWorkbook(fis);
		sheet = workbook.getSheet(sheetName);
		
		// If sheet not exists then create new sheet
		if(workbook.getSheetIndex(sheetName) == -1) {
			workbook.createSheet(sheetName);
			sheet = workbook.getSheet(sheetName);			
		}
		// if row not exists  then create a new row
		if(sheet.getRow(rowNum) == null ) {
			sheet.createRow(rowNum);
			row = sheet.getRow(rowNum);
		}
		
		cell = row.createCell(colNum);
		cell.setCellValue(data);
		
		fos = new FileOutputStream(path);
		
		workbook.write(fos);
		
		workbook.close();
		fos.close();
		fis.close();		
	}
	
	public void fillGreenColor(String sheetName, int rowNum, int colNum) throws IOException {
		fis = new FileInputStream(path);
		workbook = new XSSFWorkbook(fis);
		
		sheet = workbook.getSheet(sheetName);
		
		row = sheet.getRow(rowNum);
		cell = row.getCell(colNum);
		
		style = workbook.createCellStyle();
		
		style.setFillBackgroundColor(IndexedColors.GREEN.getIndex());
		style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
		
		cell.setCellStyle(style);
		
		workbook.write(fos);
		
		workbook.close();
		fos.close();
		fis.close();	
	}
	
	public void fillRedColor(String sheetName, int rowNum, int colNum) throws IOException {
		fis = new FileInputStream(path);
		workbook = new XSSFWorkbook(fis);
		
		sheet = workbook.getSheet(sheetName);
		
		row = sheet.getRow(rowNum);
		cell = row.getCell(colNum);
		
		style = workbook.createCellStyle();
		
		style.setFillBackgroundColor(IndexedColors.RED.getIndex());
		style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
		
		cell.setCellStyle(style);
		
		workbook.write(fos);
		
		workbook.close();
		fos.close();
		fis.close();	
	}
	
	
}
