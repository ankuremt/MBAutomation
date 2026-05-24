package ExtentReportListener;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ExtentReporterNG {

    private static ExtentReports extent;
    private static ThreadLocal<ExtentTest> extentTest = new ThreadLocal<>();

  
    public static void initReports() {
        if (extent == null) {
            String reportDir = System.getProperty("user.dir") + File.separator + "test-output";
            new File(reportDir).mkdirs();

            String reportPath = reportDir + File.separator + "ExtentReport.html";
            ExtentSparkReporter spark = new ExtentSparkReporter(reportPath);
            spark.config().setTheme(Theme.STANDARD);
            spark.config().setDocumentTitle("Automation Test Report");
            spark.config().setReportName("Test Execution Report");

            extent = new ExtentReports();
            extent.attachReporter(spark);

            System.out.println("✅ ExtentReports initialized at: " + reportPath);
        }
    }


    public static ExtentTest createTest(String name, String description) {
        ExtentTest test = extent.createTest(name, description);
        extentTest.set(test);
        return test;
    }

    /** Get current test */
    public static ExtentTest getTest() {
        return extentTest.get();
    }

   
    public static void logFailure(Throwable throwable, WebDriver driver, String methodName) {
        ExtentTest test = getTest();
        if (test == null) return;

        test.log(Status.FAIL, throwable);

        if (driver != null) {
            try {
                String screenshotPath = captureScreenshot(driver, methodName);
                test.addScreenCaptureFromPath(screenshotPath);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

        public static void logFailureWithClassName(Throwable throwable, WebDriver driver, String className, String methodName) {
        ExtentTest test = getTest();
        if (test == null) return;

        test.log(Status.FAIL, throwable);

        if (driver != null) {
            try {
                // filename: ClassName_MethodName_timestamp.png
                String screenshotName = className + "_" + methodName;
                String screenshotPath = captureScreenshot(driver, screenshotName);

                test.addScreenCaptureFromPath(screenshotPath);
                test.log(Status.INFO, "📸 Screenshot: " + screenshotName);

            } catch (Exception e) {
                test.log(Status.FAIL, "❌ Failed to capture screenshot: " + e.getMessage());
            }
        }
    }

    /** Capture screenshot and return relative path */
    public static String captureScreenshot(WebDriver driver, String fileBaseName) throws IOException {
        String timestamp = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());

        String screenshotDir = System.getProperty("user.dir") + "/test-output/screenshots";
        new File(screenshotDir).mkdirs();

        String fileName = fileBaseName + "_" + timestamp + ".png";
        File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        File destFile = new File(screenshotDir + "/" + fileName);
        Files.copy(srcFile.toPath(), destFile.toPath());

        return "screenshots/" + fileName;  // For Extent report display
    }

    /** Flush reports */
    public static void flushReports() {
        if (extent != null) {
            extent.flush();
            System.out.println("✅ ExtentReports flushed successfully");
        }
    }

    /** Remove ThreadLocal */
    public static void removeTest() {
        extentTest.remove();
    }
}
