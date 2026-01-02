package page;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BookingPage {
    // viết testcase cho flow booking lich khám
    // B1: login với account patient

    // B2: tìm menu "Dat lich kham" trong HomePage va click vao menu đó

    // B3: select chi nhánh muốn khám

    // B4: select doctor ở chi nhánh đã chọn

    // B5: pick ngày khám - November 30,2025

    // B6: pick giờ khám - 6:00 - 17:00

    // B7: chọn gói khám bệnh

    // B8: booking lịch khám

    private WebDriver driver;
    private WebDriverWait wait;
    private JavascriptExecutor js;

    // tìm Element
    // menu đặt lịch khám
    // <a class="nav-link text-secondary" href="/booking" data-discover="true">Đặt lịch khám</a>
    // tìm tất cả //a có trong html
    // [...] liệt kê những điều kiện để tìm element muốn lấy
    private By bookingMenuLink = By.xpath("//a[@href = '/booking']");

    //label[text() = 'Chi nhánh']/../select

    private By branchSelect = By.xpath("//label[text() = 'Chi nhánh']/../select");

    private By doctorSelect = By.xpath("//label[text() = 'Bác sĩ']/../select");
    // <abbr aria-label="31 tháng 1, 2026">31</abbr>
    private static final String dateAppointment = "//button[.//abbr[@aria-label ='%s' and text() ='%s]]";
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                //    private By dateAppointment = By.xpath("//button[.//abbr[@aria-label ='%s' and text() ='%s]]");
    public BookingPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        this.js = (JavascriptExecutor) driver;
    }

    // B1: login (dùng lại loginPage)

    // B2: hàm openBookingFromMenu
    public void openBookingFromMenu() throws InterruptedException {
            // tìm và click vào menu Booking
            // C1: dùng hàm find Element
                Thread.sleep(2000);
                WebElement bookingMenu = driver.findElement(bookingMenuLink);
                bookingMenu.click();
//            // C2: explicitWait
//            WebElement bookingMenuEx = wait.until(ExpectedConditions.elementToBeClickable(bookingMenuLink));
//            bookingMenuEx.click();
        }
    public void selectBranch(String branchName) throws Exception {
        WebElement branchElement = wait.until(ExpectedConditions.presenceOfElementLocated(branchSelect));
        // scroll xuong element muon xet
        js.executeScript(
                "arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});",
                branchElement
        );
        Select select = new Select(branchElement);
        select.selectByVisibleText(branchName);
    }

    public void selectDoctor(String doctorName) throws Exception {
        WebElement doctorElement = wait.until(ExpectedConditions.presenceOfElementLocated(doctorSelect));
        Select select = new Select(doctorElement);
        select.selectByVisibleText(doctorName);
    }

    public void pickDateAppointment(String date) throws Exception {
        // B1: mapping date vào xpath
        // date: January 30, 2025
        // => ['January', '30', '2026']
        String[] parts = date.split(" ");
        String day = parts[1].replace(",", "");
        String appointmentXpath = String.format(dateAppointment, date, day);

        WebElement dateButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(appointmentXpath)));
    }

}
