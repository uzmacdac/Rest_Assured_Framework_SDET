package api.utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders {

	@DataProvider(name = "Data")
	public String[][] getAllData() throws IOException{
		String path = System.getProperty("user.dir")+"//Test_Data//User_Test_Data.xlsx";
		ExcelUtilities utility = new ExcelUtilities(path);
		
		int rowNum = utility.getRowCount("Sheet1");
		int colNum = utility.getCellCount("Sheet1", 0);
		//int colNum = utility.getCellCount("Sheet1", rowNum);
		
		//String[][] apiData = new String[rowNum][colNum];
		 // Exclude header row
	    String[][] apiData = new String[rowNum - 1][colNum];
		
		for(int i=1 ; i<rowNum ; i++) {
			for(int j=0 ; j<colNum ; j++) {
				apiData[i-1][j] = utility.getCellData("Sheet1", i, j);
		        System.out.println("Row: " + i +" Col: " + j +" Value: " + apiData[i - 1][j]);
			}
		}
		
		return apiData;
	}
	
	@DataProvider(name = "UserNames")
	public String[] getUserNames() throws IOException {
		String path = System.getProperty("user.dir")+"//Test_Data//User_Test_Data.xlsx";
		ExcelUtilities utility = new ExcelUtilities(path);
		
		int rowNum = utility.getRowCount("Sheet1");
		
		
		String[] apiData = new String[rowNum - 1];
		
		for(int i=1 ; i<rowNum ; i++) {
			apiData[i-1] = utility.getCellData("Sheet1", i, 1);
			  
		        System.out.println("Username = [" +apiData[i - 1] + "]");
			
		}
		
		return apiData;
	}
	
	
}
