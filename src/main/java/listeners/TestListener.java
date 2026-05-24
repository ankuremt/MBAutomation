package listeners;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import ExtentReportListener.ExtentReporterNG;
import utils.EmailSend;

public class TestListener implements ITestListener {

    // Global counts
    public static int passedCount = 0;
    public static int failedCount = 0;
    public static int skippedCount = 0;

    // Class-wise summary: int[0]=pass, int[1]=fail, int[2]=skip
    public static Map<String, int[]> classSummary = new HashMap<>();

    @Override
    public void onStart(ITestContext context) {
        System.out.println("❗ Test Suite Started: " + context.getName());
        ExtentReporterNG.initReports();
    }

    @Override
    public void onTestStart(ITestResult result) {

        // Read @Test annotation name if provided
        org.testng.annotations.Test testAnnotation = result.getMethod()
                .getConstructorOrMethod()
                .getMethod()
                .getAnnotation(org.testng.annotations.Test.class);

        String testName;
        if (testAnnotation != null && !testAnnotation.testName().trim().isEmpty()) {
            testName = testAnnotation.testName();
        } else {
            testName = result.getMethod().getMethodName();
        }

        // Add class name before test name
        String className = result.getTestClass().getRealClass().getSimpleName();
        String finalTestName = className + " - " + testName;

        String description = result.getMethod().getDescription();
        if (description == null)
            description = "";

        ExtentReporterNG.createTest(finalTestName, description);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        passedCount++;
        updateClassSummary(result, 0); // 0 = passed
        ExtentTest test = ExtentReporterNG.getTest();
        if (test != null)
            test.log(Status.PASS, "✔ Test Passed");
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        skippedCount++;
        updateClassSummary(result, 2); // 2 = skipped
        ExtentTest test = ExtentReporterNG.getTest();
        if (test != null) {
            if (result.getThrowable() != null)
                test.skip(result.getThrowable());
            else
                test.skip("Test Skipped");
        }
    }

    @Override
    public void onTestFailure(ITestResult result) {
        failedCount++;
        updateClassSummary(result, 1); // 1 = failed

        String className = result.getTestClass().getRealClass().getSimpleName();
        String methodName = result.getMethod().getMethodName();

        Object instance = result.getInstance();
        WebDriver driver = null;

        if (instance instanceof WebDriverProvider) {
            driver = ((WebDriverProvider) instance).getDriver();
        }

        // Log class + method name in Extent Report
        ExtentTest test = ExtentReporterNG.getTest();
        if (test != null) {
            test.log(Status.FAIL, "❌ FAILED in Class: **" + className + "**, Test: **" + methodName + "**");
        }

        // Include class name in screenshot file
        ExtentReporterNG.logFailureWithClassName(result.getThrowable(), driver, className, methodName);
    }

    @Override
    public void onFinish(ITestContext context) {

        ExtentReporterNG.flushReports();
        System.out.println("Test Suite Finished: " + context.getName());

        // Build class-wise summary BEFORE sending email
        StringBuilder classWiseSummary = new StringBuilder();
        classWiseSummary.append("\n===== CLASS-WISE SUMMARY =====\n\n");

        for (Map.Entry<String, int[]> entry : classSummary.entrySet()) {
            String className = entry.getKey();
            int[] counts = entry.getValue();

            classWiseSummary.append("Class: ").append(className).append("\n");
            classWiseSummary.append("Passed: ").append(counts[0]).append("\n");
            classWiseSummary.append("Failed: ").append(counts[1]).append("\n");
            classWiseSummary.append("Skipped: ").append(counts[2]).append("\n\n");
        }

        System.out.println(classWiseSummary.toString());

        // Send email if enabled via testng.xml
        try {
        	String testName = context.getCurrentXmlTest() != null
        	        ? context.getCurrentXmlTest().getName()
        	        : "DefaultTest";
            String triggerEmail = context.getSuite().getParameter("SendEmail");
            System.out.println("triggerEmail param: " + triggerEmail);

            if ("true".equalsIgnoreCase(triggerEmail)) {
                String reportPath = System.getProperty("user.dir") + "/test-output/ExtentReport.html";
                EmailSend.sendEmailWithReport(reportPath, classWiseSummary.toString(),testName);
                System.out.println("Email sent after suite execution.");
            } else {
                System.out.println("Skipping email (not triggered via testng.xml)");
            }
        } catch (Exception e) {
            System.err.println("Failed to send report email: " + e.getMessage());
        }

        // Global summary
        System.out.println("===== FINAL TEST SUMMARY =====");
        System.out.println("Total: " + (passedCount + failedCount + skippedCount));
        System.out.println("Passed: " + passedCount);
        System.out.println("Failed: " + failedCount);
        System.out.println("Skipped: " + skippedCount);

        // Print failed test details
        System.out.println("\n===== FAILED TEST DETAILS =====");
        for (ITestResult r : context.getFailedTests().getAllResults()) {
            System.out.println("❌ " + r.getTestClass().getRealClass().getSimpleName()
                    + " → " + r.getMethod().getMethodName());
        }
    }

    // Update class-wise pass/fail/skip counts
    private void updateClassSummary(ITestResult result, int index) {
        String className = result.getTestClass().getRealClass().getSimpleName();
        classSummary.putIfAbsent(className, new int[3]);
        classSummary.get(className)[index]++;
    }

    public interface WebDriverProvider {
        WebDriver getDriver();
    }
}