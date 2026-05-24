package listeners;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;
import com.aventstack.extentreports.Status;
import ExtentReportListener.ExtentReporterNG;

public class RetryAnalyzer implements IRetryAnalyzer {

    private int retryCount = 0;
    private static final int MAX_RETRY_COUNT = 2;

    @Override
    public boolean retry(ITestResult result) {
        Throwable cause = result.getThrowable();

        if (cause instanceof org.openqa.selenium.StaleElementReferenceException && retryCount < MAX_RETRY_COUNT) {
            retryCount++;

            // Log retry info in Extent Report
            ExtentReporterNG.getTest().log(Status.WARNING,
                    "Retrying test: " + result.getName() +
                    " (Attempt " + (retryCount + 1) + "/" + (MAX_RETRY_COUNT + 1) + 
                    ") due to: " + cause.getClass().getSimpleName());

            return true;
        }
        return false;
    }
}
