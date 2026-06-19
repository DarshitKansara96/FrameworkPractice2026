package utility;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.DataProvider;

import com.google.common.collect.Table.Cell;

public class ExcelUtility {
	
	public static Object[][] getData() throws Exception {
		
		File f = new File(".//DataProvideSample.xlsx");
		FileInputStream fis = new FileInputStream(f);
		Workbook w = WorkbookFactory.create(fis);
		
		Sheet s = w.getSheetAt(0);
		
		int rowCount = s.getLastRowNum();
		
		int colCount = s.getRow(0).getPhysicalNumberOfCells();
		
		Object[][] data = new Object[rowCount][colCount];
		
		for(int i=1; i<=rowCount; i++) {
		Row row = s.getRow(i);
			
		for(int j=0 ; j<=colCount; j++) {
			org.apache.poi.ss.usermodel.Cell cell = row.getCell(j);
			
			DataFormatter df = new DataFormatter();
			
			data[i-1][j] = df.formatCellValue(cell);
			
		}
		
		}
		w.close();
		return data;
	}
	
	@DataProvider(name = "credentials")
	public Object[][] getTestData() throws Exception{
		
		return ExcelUtility.getData();
		
	}

}
