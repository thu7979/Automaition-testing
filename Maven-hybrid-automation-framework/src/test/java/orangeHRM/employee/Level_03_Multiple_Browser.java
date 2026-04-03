package orangeHRM.employee;

import core.BasePage;
import core.Basetest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.Random;

public class Level_03_Multiple_Browser extends Basetest {
       private WebDriver driver;

    // lấy được nhiều biến

        @Parameters ({"browser"})
        @BeforeClass
        public void beforeclass(String browserName) {
            // gọi hamf ra để sử dụng
          driver = getBrowserDriver(browserName);


            driver = new FirefoxDriver();

            firstname = "dangthuduy" + new Random().nextInt(99);
            lastname = "Thu";
            fullname = firstname + " " + lastname;
            emailaddress = "dangduy" + new Random().nextInt(999) + "@gmail.com"; // đây là hàn random email để kh bị lập lại
            password = "Duythu567@@";
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
            driver.manage().window().maximize();
            number = "0946744488";
        }

        @Test
        public void TC_01_orangeHRM()  {


        }
        private Boolean loadingicon() {
            return new WebDriverWait(driver, Duration.ofSeconds(3)).until(ExpectedConditions.invisibilityOfAllElements(driver.findElements(By.cssSelector("oxd-loading-spinner"))));
        }

        @AfterClass
    public void afterclass () {

        }
    String firstname, lastname, fullname, emailaddress, password, employeeID, number;

}
