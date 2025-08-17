package utils;

import java.io.*;

import org.apache.poi.xssf.usermodel.*;

public class ExcelUtils{
	public static String[] getExcelData(int row) throws FileNotFoundException, IOException {
		FileInputStream fis = null;
		XSSFWorkbook wb = null;
		XSSFSheet sheet = null;
		XSSFRow r;
		String[] rowData = null;
		try {
			fis = new FileInputStream(System.getProperty("user.dir") + "/src/test/resources/testData/StudentData.xlsx");
			wb = new XSSFWorkbook(fis);
			sheet = wb.getSheetAt(0);
			r = sheet.getRow(row);
			int cols = r.getLastCellNum();
			
			rowData = new String[cols];
			for(int i = 0; i < cols; i++) {
				XSSFCell c = r.getCell(i);
				if(c != null) {
					switch(c.getCellType()) {
						case STRING: rowData[i] = c.getStringCellValue();
									break;
						case NUMERIC: rowData[i] = String.valueOf((long)c.getNumericCellValue());
									break;
						default: rowData[i] = "";
					}
				}
			}
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		} finally {
			wb.close();
			fis.close();
		}
		return rowData;
	}
}
