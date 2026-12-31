package pages;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.Constants;

import java.lang.reflect.Method;

public class LoginPage extends BasePage{
    public LoginPage(WebDriver driver, Logger log) {
        super(driver, log);
    }
    private final By usernameLocator = By.id("user-name");
    private final By passwordLocator = By.id("password");
    private final By submitLocator = By.id("login-button");
    private final By errorMessageLocator = By.id("error");
    String pageUrl = "https://www.saucedemo.com/";

    public InventoryPage login(String username,String password){
        log.info("Opening page");
        openUrl(pageUrl);
        log.info("Page opened!");
        log.info("Typing login credentials");
        type(username,usernameLocator);
        type(password,passwordLocator);
        click(submitLocator);
        return new InventoryPage(driver,log);
    }

}
