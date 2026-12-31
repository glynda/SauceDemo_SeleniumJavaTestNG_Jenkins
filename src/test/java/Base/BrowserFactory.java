package Base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

import javax.print.DocFlavor.URL;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class BrowserFactory {
    private static Logger log = LogManager.getLogger(BrowserFactory.class);

    public static WebDriver openBrowser(String browser) {
        WebDriver driver;

        if (browser == null || browser.isBlank()) {
            browser = System.getProperty("browser", "chrome");
        }

        log.info("Opening browser: " + browser);

        driver = switch (browser.toLowerCase()) {
            case "chrome" -> new ChromeDriver();                     
            
            case "firefox" -> new FirefoxDriver();
            
            case "edge" -> new EdgeDriver();           
           
            default -> {
                log.warn("Unsupported browser '" + browser + "'; launching Chrome.");
                yield new ChromeDriver();
            }
        };

        return driver;
    }
}


