package page;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.JavascriptExecutor;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;


public class HomePage {
    private WebDriver driver;
    private WebDriverWait wait;
    private JavascriptExecutor js;

    // locator
    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        this.js = (JavascriptExecutor) driver;
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
// locator menu
    private final By sidebarMenuItems = By.cssSelector(".oxd-main-menu-item-wrapper a.oxd-main-menu-item");
    private final By sidebarMenuNames = By.cssSelector(".oxd-main-menu-item-wrapper span.oxd-main-menu-item--name");

    // lấy danh sách ten cac menu trong item sidebar
    public List<String> getSidebarMenuItems() {
        // gọi list menu từ html
        List<WebElement> menuItems = driver.findElements(sidebarMenuItems);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        List<String> menuNames = new ArrayList<>();
        for (WebElement menuElemment : menuItems) {
            // trim xóa space du thua
            String text = menuElemment.getText().trim();
            menuNames.add(text);
        }
        return menuNames;
    }

    private final By headerElement = By.tagName("header");
    private final By footerElement = By.tagName("footer");
    private final By emailField = By.name("email");

    public WebElement getEmailField() {
        return driver.findElement(emailField);
    }

    public void scrollToBottom() {
        js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
    }

    public void scrollToTop() {
        js.executeScript("window.scrollTo(0, 0);");
    }

    public void scrollToElement(WebElement element) {
        js.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'end'});", element);
        js.executeScript("arguments[0].style.border ='2px solid red';", element);
    }

    //    highlight item trên html
//    import code javascript vào html thông qua selenium
    public void highlightMenuByName(String menuName, long delay){
//        findElements: return list element
        List<WebElement> menuElements = driver.findElements(sidebarMenuNames);
        JavascriptExecutor js = (JavascriptExecutor) driver;
//        highlight
//        B1: Duyet tung menu trong list menu tu html
//        B2: luu style cu cua menu de sau khi highlight xong thi tra ve nhu cu
//        B3: highlight va cho khoang 1s
//        B4: tra ve style ban dau
    }
}

