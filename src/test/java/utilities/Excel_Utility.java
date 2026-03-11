package utilities;

import java.io.FileInputStream;
import java.io.IOException;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Excel_Utility {
	
	public static String getCellData(String path, String sheet, int row, int col) throws IOException {
		FileInputStream fis = new FileInputStream(path);
		XSSFWorkbook workbook = new XSSFWorkbook(fis);
		String data = workbook.getSheet(sheet).getRow(row).getCell(col).getStringCellValue();
		workbook.close();
		return data;
	}

}
