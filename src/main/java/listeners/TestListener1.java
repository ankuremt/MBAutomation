package listeners;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.testng.*;

import ExtentReportListener.ExtentReporterNG;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class TestListener1 implements ITestListener {

    // Counters
    public static int passedCount = 0;
    public static int failedCount = 0;
    public static int skippedCount = 0;

    @Override
    public void onStart(ITestContext context) {
        System.out.println("❗ Test Suite Started: " + context.getName());
        // ExtentReporterNG will handle report initialization
    }

    @Override
    public void onTestStart(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        String testDescription = result.getMethod().getDescription();

        // Create ExtentTest for this test and set in ThreadLocal
        ExtentTest test = ExtentReporterNG.getTest();
        test = ExtentReporterNG.getTest(); // ensure ThreadLocal is used
        test = ExtentReporterNG.getTest();
        test = ExtentReporterNG.getTest();
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        passedCount++;
        ExtentTest test = ExtentReporterNG.getTest();
        if (test != null) {
            test.log(Status.PASS, "Test Passed");
        }
    }

    @Override
    public void onTestFailure(ITestResult result) {
        failedCount++;

        Object testInstance = result.getInstance();
        WebDriver driver = ((WebDriverProvider) testInstance).getDriver();

        String screenshotPath = null;
        try {
            if (driver != null) {
                screenshotPath = captureScreenshot(driver, result.getMethod().getMethodName());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Log to ExtentReports
        ExtentTest extentTest = ExtentReporterNG.getTest();
        if (extentTest != null) {
            extentTest.fail(result.getThrowable());
            if (screenshotPath != null) {
                extentTest.addScreenCaptureFromPath(screenshotPath, "Screenshot on failure");
            }
        }
    }


    @Override
    public void onTestSkipped(ITestResult result) {
        skippedCount++;
        ExtentTest test = ExtentReporterNG.getTest();
        if (test != null) {
            if (result.getThrowable() != null) {
                test.skip(result.getThrowable());
            } else {
                test.skip("Test Skipped");
            }
        }
    }

    @Override
    public void onFinish(ITestContext context) {
        System.out.println("✅ Test Suite Finished: " + context.getName());
        System.out.println("Total: " + (passedCount + failedCount + skippedCount));
        System.out.println("Passed: " + passedCount);
        System.out.println("Failed: " + failedCount);
        System.out.println("Skipped: " + skippedCount);
    }

    // Screenshot capture
    public String captureScreenshot(WebDriver driver, String methodName) throws IOException {
        String timestamp = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
        String screenshotDir = System.getProperty("user.dir") + "/test-output/screenshots";
        File dir = new File(screenshotDir);
        if (!dir.exists()) dir.mkdirs();

        String fileName = methodName + "_" + timestamp + ".png";
        String fullPath = screenshotDir + "/" + fileName;

        File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        FileUtils.copyFile(srcFile, new File(fullPath));

        return "screenshots/" + fileName; // relative path for Extent
    }

    // Interface to expose WebDriver from test classes
    public interface WebDriverProvider {
        WebDriver getDriver();
    }
}
