package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import java.text.SimpleDateFormat;
import java.util.Date;

public class ExtendReportManager {

    private static ExtentReports extent;
    private static ExtentTest test;

    public static ExtentReports getInstance() {
        if (extent == null) {

            String timeStamp =
                    new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss")
                            .format(new Date());

            String reportPath = System.getProperty("user.dir")
                    + "/" + ConfigReader.getReportPath()
                    + "/Report_" + timeStamp + ".html";

            ExtentSparkReporter spark =
                    new ExtentSparkReporter(reportPath);

            spark.config().setReportName("Automation Test Report");
            spark.config().setDocumentTitle("Test Execution Report");
            spark.config().setTheme(Theme.DARK);
            spark.config().setTimeStampFormat("yyyy-MM-dd");
            extent = new ExtentReports();
            extent.attachReporter(spark);
        }
        return extent;
    }
    // hàm tạo testcase mới
    public static ExtentTest createTest(String testName, String description) {
        test = getInstance().createTest(testName, description);
        return test;
    }
public static ExtentTest getTest(String testName) {
    return test;
}
    public static void flushReport() {
        if (extent != null) {
            extent.flush();
        }
   }
}
