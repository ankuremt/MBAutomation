package utils;

import org.testng.annotations.DataProvider;

public class DataProviderUtils {

    @DataProvider(name = "solrQueriesFromExcel")
    public static Object[][] getSolrQueriesFromExcel() {
        String filePath = "src/test/resources/SolrQueries.xlsx";
        String sheetName = "Queries";
        return ExcelutilsUpdated.getExcelData(filePath, sheetName);
    }
}

