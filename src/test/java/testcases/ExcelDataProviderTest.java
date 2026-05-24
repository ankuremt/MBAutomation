package testcases;


import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import utils.Excelutils;

import java.util.List;
import java.util.Map;

public class ExcelDataProviderTest {

    String filePath = "src/test/resources/TestData.xlsx";
    String sheetName = "Sheet1";

    @DataProvider(name = "excelData")
    public Object[][] excelDataProvider() {
        List<Map<String, String>> testData = Excelutils.getTestData(filePath, sheetName);

        // Convert List<Map> into Object[][] for TestNG
        Object[][] data = new Object[testData.size()][1];
        for (int i = 0; i < testData.size(); i++) {
            data[i][0] = testData.get(i);
        }
        return data;
    }

    @Test(priority =0,dataProvider = "excelData")
    public void testLogin(Map<String, String> data) {
        // Access column by name
        String username = data.get("Name");     //these are the column one heading 
        String password = data.get("EmailID"); //these are the column two heading 

        System.out.println("Running test with -> Username: " + username + ", Password: " + password);
        // e.g. loginPage.login(username, password);
    }

    @Test(priority =1,dataProvider = "excelData")
    public void testEmail(Map<String, String> data) {
        String email = data.get("EmailID");
        System.out.println("Validating email: " + email);
        // e.g. emailValidator.validate(email);
    }
}
