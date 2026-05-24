package utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.util.*;

public class ExcelReader {

    /**
     * Reads the given Excel sheet, filters rows by the TestName column matching the given testName,
     * and returns a list of maps (column header -> cell value).
     *
     * @param filePath full path to Excel file
     * @param sheetName name of the sheet to read (e.g., "Sheet1")
     * @param testName value to match in the "TestName" column (e.g., "TC_01")
     * @return list of filtered row data maps
     */
    public static List<Map<String, String>> getFilteredDataByTestName(String filePath, String sheetName, String testName) {

        List<Map<String, String>> dataList = new ArrayList<>();

        try (FileInputStream fis = new FileInputStream(filePath);
             Workbook workbook = new XSSFWorkbook(fis)) {

            Sheet sheet = workbook.getSheet(sheetName);
            if (sheet == null) {
                throw new RuntimeException("Sheet '" + sheetName + "' NOT found in Excel file: " + filePath);
            }

            Row headerRow = sheet.getRow(0);
            int colCount = headerRow.getLastCellNum();

            // Find the index of the "TestName" column (case-insensitive)
            int testNameColIndex = -1;
            for (int col = 0; col < colCount; col++) {
                Cell cell = headerRow.getCell(col);
                if (cell != null && "TestName".equalsIgnoreCase(cell.getStringCellValue().trim())) {
                    testNameColIndex = col;
                    break;
                }
            }
            if (testNameColIndex == -1) {
                throw new RuntimeException("Column 'TestName' not found in sheet '" + sheetName + "'");
            }

            // Loop through rows and filter by TestName value
            for (int i = 1; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                if (row == null) continue;

                Cell testNameCell = row.getCell(testNameColIndex);
                String cellTestName = getCellValue(testNameCell).trim();

                if (testName.equalsIgnoreCase(cellTestName)) {
                    Map<String, String> rowData = new LinkedHashMap<>();
                    for (int col = 0; col < colCount; col++) {
                        String header = headerRow.getCell(col).getStringCellValue().trim();
                        String value = getCellValue(row.getCell(col));
                        rowData.put(header, value);
                    }
                    dataList.add(rowData);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return dataList;
    }
    
    private static String getCellValue(Cell cell) {
        if (cell == null) return "";

        switch (cell.getCellType()) {
            case STRING:
                return cell.getStringCellValue();

            case NUMERIC:
                if (DateUtil.isCellDateFormatted(cell)) {
                    return String.valueOf(cell.getDateCellValue());
                }
                return String.valueOf((long) cell.getNumericCellValue());

            case BOOLEAN:
                return String.valueOf(cell.getBooleanCellValue());

            case FORMULA:
                return cell.getCellFormula();

            case BLANK:
                return "";

            default:
                return "";
        }
    }
}
