package tests;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import utils.ExtendReportManager;

import java.time.Duration;

public class BaseTest {
    protected WebDriver driver;
    protected ExtentTest extentTest;

    // hàm khởi tạo Extent Report trước  khi chạy tất cả các test
    @BeforeSuite
    public void setUpSuite(){
        ExtendReportManager.getInstance();
    }
    @AfterSuite
    public void tearDownSuite(){
        ExtendReportManager.flushReport();
    }


    @BeforeMethod
    public void setUp(ITestResult result){

        // tạo testcase trong report
        String testName = result.getMethod().getMethodName();
        String testDescription = result.getMethod().getDescription();
        if(testDescription == null || testDescription.isEmpty()){
            testDescription = "Test case " + testName;
        }
        extentTest = ExtendReportManager.createTest(testName, testDescription);

        // b1: cấu hình ChromeDriver
        WebDriverManager.chromedriver().setup();

        // b2: cấu hình các tùy chọn
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        // b3: khỏi tạo ChromeDriver
        driver = new ChromeDriver(options);

        // b4: Đợi khoảng 10s
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }
    @AfterMethod
    public void tearDown(ITestResult result){
        // kiểm tra ket qua va log vao report
        if(result.getStatus() == ITestResult.SUCCESS){
            extentTest.pass("Test case passed: " + result.getMethod().getMethodName());
        }

        if(result.getStatus() == ITestResult.FAILURE){
            extentTest.fail("Test case failed: " + result.getMethod().getMethodName());
            if(result.getThrowable()!=null){
                extentTest.fail(result.getThrowable());
            }
        }
        if(driver != null){
            driver.quit();
        }
    }
}
