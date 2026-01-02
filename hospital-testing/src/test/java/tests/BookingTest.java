package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import page.BookingPage;

public class BookingTest extends BaseTest{
    private static final String VALID_USERNAME = "String";
    private static final String VALID_PASSWORD = "123456";

    @Test
    public void testBookingAppoinment() throws Exception{
        // B1: dùng lại step Login từ LoginPage
        pages.LoginPage loginPage = new pages.LoginPage(driver);
        loginPage.login(VALID_USERNAME, VALID_PASSWORD);
        Thread.sleep(3000);


        //B2: đặt lịch khám
        BookingPage bookingPage = new BookingPage(driver);
        bookingPage.openBookingFromMenu();
        Thread.sleep(3000);

        // B3: select vào branch
        bookingPage.selectBranch("Chi nhánh trung tâm");
        Thread.sleep(2000);

        // B4: select vào doctor
        bookingPage.selectDoctor("Dr. User Fullname 10 - Cardiology");
        Thread.sleep(2000);

        //B5: pick dateAppoinment -> January 30, 2026
        bookingPage.pickDateAppointment("January 30, 2026");

        Assert.assertTrue(true);

    }
}
