package core;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.time.Duration;
import java.util.Random;

import static core.BrowserList.CHROME;

public class Basetest {
    private WebDriver driver;
    protected WebDriver getBrowserDriver (String browserName) {
        BrowserList browserList = BrowserList.valueOf(browserName.toUpperCase());
            switch (browserList) {
                case CHROME :
                    driver = new ChromeDriver() ;
                    break;
                case FIREFOX:
                    driver = new FirefoxDriver() ;
                    break;
                case EDGE:
                    driver = new EdgeDriver() ;
                    break;
                default:
                    throw new RuntimeException("browserName is not valid");
            }
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
            driver.manage().window().maximize();
            return driver;

        }

    protected WebDriver getBrowserDriver (String browserName, String URL) {
        BrowserList browserList = BrowserList.valueOf(browserName.toUpperCase());
        switch (browserList) {
            case CHROME :
                driver = new ChromeDriver() ;
                break;
            case FIREFOX:
                driver = new FirefoxDriver() ;
                break;
            case EDGE:
                driver = new EdgeDriver() ;
                break;
            default:
                throw new RuntimeException("browserName is not valid");
        }
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        driver.manage().window().maximize();
        driver.get(URL);
        return driver;

    }

    protected int getRamdomNumber () {
        return new Random().nextInt(999);
    }
}
