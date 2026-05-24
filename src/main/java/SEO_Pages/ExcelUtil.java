package SEO_Pages;

import java.io.FileInputStream;
import org.apache.poi.ss.usermodel.*;                 // For Workbook, Sheet, Row, Cell
import org.apache.poi.xssf.usermodel.XSSFWorkbook;    // For .xlsx files
public class ExcelUtil {

	public static Object[][] readExcelData(String filePath, String sheetName) throws Exception {
        FileInputStream file = new FileInputStream(filePath);
        Workbook workbook = new XSSFWorkbook(file);
   
        final Sheet sheet=workbook.getSheet(sheetName);   //Read the sheet by tab name
        
        int rowCount = sheet.getPhysicalNumberOfRows();
        int colCount = sheet.getRow(0).getPhysicalNumberOfCells();

        Object[][] data = new Object[rowCount - 1][colCount];

        for (int j = 1; j < rowCount; j++) {
            Row row = sheet.getRow(j);
            for (int k = 0; k < colCount; k++) {
                Cell cell = row.getCell(k);
                data[j - 1][k] = cellToString(cell);
            }
        }
        

        workbook.close();
        file.close();
        return data;
    }

	private static String cellToString(Cell cell) {
	    if (cell == null) return "";

	    switch (cell.getCellType()) {
	        case STRING:
	            return cell.getStringCellValue();
	        case NUMERIC:
	            return String.valueOf(cell.getNumericCellValue());
	        case BOOLEAN:
	            return String.valueOf(cell.getBooleanCellValue());
	        case FORMULA:
	            return cell.getCellFormula();
	        default:
	            return "";
	    }
	}
}
