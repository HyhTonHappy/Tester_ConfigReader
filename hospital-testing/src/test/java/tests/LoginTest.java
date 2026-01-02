package tests;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import org.openqa.selenium.WebDriver;
import utils.ConfigReader;

import java.util.logging.Logger;

public class LoginTest extends BaseTest {
    private static final String VALID_USERNAME = ConfigReader.getAdminUsername();
    private static final String VALID_PASSWORD = ConfigReader.getAdminPassword();
    private static final String INVALID_USERNAME = "wronguser";
    private static final String INVALID_PASSWORD = "wrongpassword";

    @Test
    public void testLoginSuccess() throws Exception {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(VALID_USERNAME, VALID_PASSWORD);

        Thread.sleep(3000);

        String currentUrl = driver.getCurrentUrl();
        Assert.assertFalse(currentUrl.contains("login"));
    }
}
