package utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.*;

public class Excelutils {

    // Read Excel and return list of maps
    public static List<Map<String, String>> getTestData(String filePath, String sheetName) {
        List<Map<String, String>> allData = new ArrayList<>();

        try (FileInputStream fis = new FileInputStream(filePath);
             Workbook workbook = new XSSFWorkbook(fis)) {

            Sheet sheet = workbook.getSheet(sheetName);
            Row headerRow = sheet.getRow(0);

            int colCount = headerRow.getPhysicalNumberOfCells();
            int rowCount = sheet.getPhysicalNumberOfRows();

            // Loop through each data row
            for (int i = 1; i < rowCount; i++) {
                Row row = sheet.getRow(i);
                Map<String, String> rowData = new HashMap<>();

                for (int j = 0; j < colCount; j++) {
                    String columnName = headerRow.getCell(j).getStringCellValue().trim();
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

    // Convert cell to String safely
    private static String getCellValue(Cell cell) {
        if (cell == null) return "";
        switch (cell.getCellType()) {
            case STRING:  return cell.getStringCellValue();
            case NUMERIC: return DateUtil.isCellDateFormatted(cell)
                                ? cell.getDateCellValue().toString()
                                : String.valueOf(cell.getNumericCellValue());
            case BOOLEAN: return String.valueOf(cell.getBooleanCellValue());
            case FORMULA: return cell.getCellFormula();
            default:      return "";
        }
    }
}

