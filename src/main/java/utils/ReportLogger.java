package utils;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import org.apache.logging.log4j.Logger;
import ExtentReportListener.ExtentReporterNG;

public class ReportLogger {

    private Logger logger;

    public ReportLogger(Logger logger) {
        this.logger = logger;
    }

    public void info(String message) {
        logger.info(message);  // console log
        ExtentTest test = ExtentReporterNG.getTest();
        if (test != null) {
            test.log(Status.INFO, message);  // use this when log to Extent report is needed
        }
    }

    public void error(String message) {
        logger.error(message);  // console log
        ExtentTest test = ExtentReporterNG.getTest();
        if (test != null) {
            test.log(Status.FAIL, message);  // use this when logas failed in Extent report
            
        }
    }
}
