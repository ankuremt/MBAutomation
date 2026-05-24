package utils;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.File;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;

public class DataProviders {

    @DataProvider(name = "DataProviders")
    public Object[][] getData(Method method) {

        // Get test class name (e.g., ContactTest, HomePageTest)
        String testClassName = method.getDeclaringClass().getSimpleName();

        // Get testName from @Test annotation
        String testName = method.getAnnotation(Test.class).testName();

        // Load Excel file directly from src/test/resources
        String filePath = System.getProperty("user.dir") 
                          + "/src/test/resources/testdata/" 
                          + testClassName + ".xlsx";

        File file = new File(filePath);
        if (!file.exists()) {
            throw new RuntimeException("Excel file not found for test class: " + testClassName
                                       + " at path: " + filePath);
        }

        // Use ExcelReader to get filtered data for this testName
        List<Map<String, String>> data = ExcelReader.getFilteredDataByTestName(filePath, "Sheet1", testName);

        if (data.isEmpty()) {
            throw new RuntimeException("No test data found for testName: " + testName 
                                       + " in file: " + filePath);
        }

        // Convert list to Object[][] for TestNG
        Object[][] result = new Object[data.size()][1];
        for (int i = 0; i < data.size(); i++) {
            result[i][0] = data.get(i);
        }
        return result;
    }
}
