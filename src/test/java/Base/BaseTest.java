package Base;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import java.lang.reflect.Method;


public class BaseTest {
    protected WebDriver driver;
    protected Logger log;
    String browser;
    
    @Parameters({ "browser" })
    @BeforeMethod(alwaysRun = true)
    public void setUp(Method method, @Optional("chrome") String browser) {
        this.browser = browser;
       
        String className = method.getDeclaringClass().getSimpleName();
        log = LogManager.getLogger(method.getDeclaringClass());
        log.info("Running " + className + "." + method.getName() + " in " + browser);

        driver = BrowserFactory.openBrowser(browser);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            log.info("Browser is closed.");
        }
    }
}









