package orangeHRM.employee;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.Random;

import static org.testng.Assert.assertTrue;

public class Level_01_DontRepeatYourseft {
        WebDriver driver;
        String firstname, lastname, fullname, emailaddress, password, employeeID, number;

        @BeforeClass
        public void beforeclass() {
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
        public void TC_01_orangeHRM() throws InterruptedException {
            driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
            driver.findElement(By.xpath("//input[@name='username']")).sendKeys("Admin");
            driver.findElement(By.xpath("//input[@name='password']")).sendKeys("admin123");

            driver.findElement(By.xpath("//button[contains(string(),'Login')]")).click();

            Assert.assertTrue(driver.findElement(By.xpath("//h6[text()='Dashboard']")).isDisplayed());

            //cho loading tắt moiws click
//        assertTrue(loadingicon());

            driver.findElement(By.xpath("//span[text()='PIM']")).click();
            driver.findElement(By.xpath("//a[text()='Add Employee']")).click();
            Thread.sleep(500);
//        assertTrue(loadingicon());

            driver.findElement(By.xpath("//input[@name='firstName']")).sendKeys(firstname);
            driver.findElement(By.xpath("//input[@name='lastName']")).sendKeys(lastname);
            employeeID = driver.findElement(By.xpath("//label[text()='Employee Id']//parent::div//following-sibling::div/input")).getDomProperty("value");
            assertTrue(loadingicon());

            driver.findElement(By.cssSelector(".oxd-switch-input.oxd-switch-input--active")).click();
            driver.findElement(By.xpath("//label[text()='Username']//parent::div//following-sibling::div/input")).sendKeys(emailaddress);
            driver.findElement(By.xpath("//label[text()='Password']//parent::div//following-sibling::div/input")).sendKeys(password);
            driver.findElement(By.xpath("//label[text()='Confirm Password']//parent::div//following-sibling::div/input")).sendKeys(password);

            driver.findElement(By.xpath("//button[contains(string(),'Save')]")).click();

            driver.findElement(By.xpath("//p[text()='Successfully Saved']")).isDisplayed();
            Thread.sleep(2000);
            assertTrue(loadingicon());
            assertTrue(loadingicon());
            //KIỂM TRA DỮ LIỆU có giống nhau ko NÊN DÙNG ASSERT
            Assert.assertEquals(driver.findElement(By.xpath("//input[@name='firstName']")).getDomProperty("value"),firstname);
            Assert.assertEquals(driver.findElement(By.xpath("//input[@name='lastName']")).getDomProperty("value"),lastname);
            Assert.assertEquals(driver.findElement(By.xpath("//label[text()='Employee Id']//parent::div//following-sibling::div/input")).getDomProperty("value"),employeeID);

            driver.findElement(By.xpath("//a[text()='Immigration']")).click();
            Thread.sleep(1000);

            driver.findElement(By.xpath("//h6[text()='Assigned Immigration Records']//parent::div//button")).click();

            driver.findElement(By.xpath("//label[text()='Number']//parent::div//following-sibling::div/input")).sendKeys("0946744488");
            driver.findElement(By.cssSelector(".oxd-textarea--resize-vertical")).sendKeys("Your review has been accepted for moderation");
            driver.findElement(By.xpath("//button[contains(string(),'Save')]")).click();
            Thread.sleep(2000);
            driver.findElement(By.xpath("//p[text()='Successfully Saved']")).isDisplayed();


            driver.findElement(By.cssSelector(".oxd-icon-button.oxd-table-cell-action-space>i.oxd-icon.bi-pencil-fill")).click();

            //hiển thị nên dùng true
            Assert.assertTrue(driver.findElement(By.xpath("//label[text()='Number']//parent::div//following-sibling::div/input")).isDisplayed());
            Assert.assertTrue(driver.findElement(By.cssSelector(".oxd-textarea--resize-vertical")).isDisplayed());

            driver.findElement(By.cssSelector("i.oxd-icon.bi-caret-down-fill.oxd-userdropdown-icon")).click();
            driver.findElement(By.xpath("//a[text()='Logout']")).click();

            driver.findElement(By.xpath("//input[@name='username']")).sendKeys(emailaddress);
            driver.findElement(By.xpath("//input[@name='password']")).sendKeys(password);

            driver.findElement(By.xpath("//button[contains(string(),'Login')]")).click();

            Assert.assertTrue(driver.findElement(By.cssSelector(".oxd-topbar-header-breadcrumb-module")).isDisplayed());
            driver.findElement(By.xpath("//span[text()='My Info']")).click();
            assertTrue(loadingicon());


            Assert.assertEquals(driver.findElement(By.xpath("//input[@name='firstName']")).getDomProperty("value"),firstname);
            Assert.assertEquals(driver.findElement(By.xpath("//input[@name='lastName']")).getDomProperty("value"),lastname);
            Assert.assertEquals(driver.findElement(By.xpath("//label[text()='Employee Id']//parent::div//following-sibling::div/input")).getDomProperty("value"),employeeID);

            Assert.assertTrue(driver.findElement(By.xpath("//input[@name='firstName']")).isEnabled()); // cho thao tác nên enable
            Assert.assertTrue(driver.findElement(By.xpath("//input[@name='lastName']")).isEnabled());
            Assert.assertFalse(driver.findElement(By.xpath("//label[text()='Employee Id']//parent::div//following-sibling::div/input")).isEnabled());

            driver.findElement(By.xpath("//a[text()='Immigration']")).click();
            assertTrue(loadingicon());

            driver.findElement(By.cssSelector("i.oxd-icon.bi-pencil-fill")).click();
            assertTrue(loadingicon());
            Assert.assertTrue(driver.findElement(By.xpath("//label[text()='Number']//parent::div//following-sibling::div/input")).isDisplayed());
            Assert.assertTrue(driver.findElement(By.cssSelector(".oxd-textarea--resize-vertical")).isDisplayed());

        }
        private Boolean loadingicon() {
            return new WebDriverWait(driver, Duration.ofSeconds(3)).until(ExpectedConditions.invisibilityOfAllElements(driver.findElements(By.cssSelector("oxd-loading-spinner"))));
        }
    }
