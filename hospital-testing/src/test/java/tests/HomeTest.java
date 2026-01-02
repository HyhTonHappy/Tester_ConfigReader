package tests;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;
import page.HomePage;
import utils.ConfigReader;

import java.util.List;

public class HomeTest extends BaseTest {
    private static final String VALID_USERNAME = ConfigReader.getAdminUsername();
    private static final String VALID_PASSWORD = ConfigReader.getAdminPassword();

    @Test
    public void testAccessHomeAfterLogin() throws InterruptedException {
        // B1: tạo object loginPage
        pages.LoginPage loginPage = new pages.LoginPage(driver);
        loginPage.login(VALID_USERNAME, VALID_PASSWORD);

        // B2: Dợi trang loading xong
        Thread.sleep(3000);

        // B3: Tạo object homepage
        HomePage homePage = new HomePage(driver);

        String currentUrl = homePage.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("/dashboard"));

        // lấy list menu trong Homepage
        List<String> actualMenuItems = homePage.getSidebarMenuItems();

        // expected menu
        List<String> expectedMenuItems = List.of(
                "Admin",
                "PIM",
                "Leave",
                "Time"
        );
        for(String expectedMenu : expectedMenuItems) {
            homePage.highlightMenuByName(expectedMenu, 500);
            Assert.assertTrue(actualMenuItems.contains(expectedMenu));
        }
    }
}
