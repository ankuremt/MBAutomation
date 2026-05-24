package testcases;



import org.testng.annotations.Test;
import utils.DBValidationPage;

public class DBContactValidationTest {

    DBValidationPage dbValidation = new DBValidationPage();

    @Test(priority = 1, description = "Validate DB fields SBMDMOBILEVERIFIED and SBMUBIRECV")
    public void validateDBFields() throws Exception {

        String startDate = "2025-12-11";  // you may parameterize this later
        int limit = 5;

        dbValidation.validateMobileVerificationAndUBIRecv(startDate, limit);
    }
}
