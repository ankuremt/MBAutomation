package utils;


import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.*;

public class ExcelutilsUpdated {

    /**
     * Reads Excel data and returns it as List<Map<String, String>>
     * Each row is a Map<ColumnName, CellValue>
     */
    public static List<Map<String, String>> getTestData(String filePath, String sheetName) {
        List<Map<String, String>> allData = new ArrayList<>();

        try (FileInputStream fis = new FileInputStream(filePath);
             Workbook workbook = new XSSFWorkbook(fis)) {

            Sheet sheet = workbook.getSheet(sheetName);
            if (sheet == null) {
                throw new RuntimeException("Sheet " + sheetName + " not found in file: " + filePath);
            }

            Row headerRow = sheet.getRow(0);
            if (headerRow == null) {
                throw new RuntimeException("No header row found in sheet: " + sheetName);
            }

            int colCount = headerRow.getPhysicalNumberOfCells();
            int rowCount = sheet.getPhysicalNumberOfRows();

            // Loop through each data row (skip header row)
            for (int i = 1; i < rowCount; i++) {
                Row row = sheet.getRow(i);
                if (row == null) continue;

                Map<String, String> rowData = new LinkedHashMap<>();

                for (int j = 0; j < colCount; j++) {
                    Cell headerCell = headerRow.getCell(j);
                    if (headerCell == null) continue;

                    String columnName = headerCell.getStringCellValue().trim();
                    String cellValue  = getCellValue(row.getCell(j)).trim();
                    rowData.put(columnName, cellValue);
                }
                allData.add(rowData);
            }
        } catch (IOException e) {
            throw new RuntimeException("Error reading Excel file: " + filePath, e);
        }

        return allData;
    }

    /**
     * Wrapper for TestNG DataProvider
     * Converts List<Map<String, String>> → Object[][]
     */
    public static Object[][] getExcelData(String filePath, String sheetName) {
        List<Map<String, String>> testData = getTestData(filePath, sheetName);
        Object[][] data = new Object[testData.size()][1];

        for (int i = 0; i < testData.size(); i++) {
            data[i][0] = testData.get(i);  // each row as one Map
        }
        return data;
    }

    /**
     * Safely convert a cell to String
     */
    private static String getCellValue(Cell cell) {
        if (cell == null) return "";
        switch (cell.getCellType()) {
            case STRING:
                return cell.getStringCellValue();
            case NUMERIC:
                if (DateUtil.isCellDateFormatted(cell)) {
                    return cell.getDateCellValue().toString();
                } else {
                    double num = cell.getNumericCellValue();
                    // remove trailing .0 if integer
                    return (num == (long) num) ? String.valueOf((long) num) : String.valueOf(num);
                }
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

