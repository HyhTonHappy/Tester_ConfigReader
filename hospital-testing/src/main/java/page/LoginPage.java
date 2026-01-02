package pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebDriver;
import utils.ConfigReader;
public class LoginPage {
    // define attribute
    // selenium => Webdriver

    private WebDriver driver;

    // define các element trong Login page
    // form username
    private By usernameField = By.name("username");

    // form password
    private By passwordField = By.name("password");
    // button login
    private By loginButton = By.xpath("//button[@type='submit']");
    // error message có trên web
    private String loginUrl = ConfigReader.getLoginUrl();

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void openLoginPage() {
        driver.get(loginUrl);
    }

    // Hàm nhập username vào form input
    public void userInput(String username) {
        // tìm element input username
        WebElement usernameElement = driver.findElement(usernameField);
        // xóa dữ liệu cũ trên form input nếu có
        usernameElement.clear();
        // nhập username vào form input
        usernameElement.sendKeys(username);
    }

    // Hàm nhập password vào form input
    public void passwordInput(String password) {
        WebElement passwordElement = driver.findElement(passwordField);
        passwordElement.clear();
        passwordElement.sendKeys(password);
    }

    // Hàm click button login
    public void clickLoginButton() {
        WebElement loginButtonElement = driver.findElement(loginButton);
        loginButtonElement.click();
    }

    //Hàm login để tổng hợp các bước login
    public void login(String username, String password) {
        openLoginPage();
        userInput(username);
        passwordInput(password);
        clickLoginButton();
    }


    // hàm get endpointURl
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}
