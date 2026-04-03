package orangeHRM.employee;

import core.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.Random;

import static org.testng.Assert.assertTrue;

public class Level_02_BasePage_1 {
       private WebDriver driver;
       private BasePage basePage ; // khai báo


        @BeforeClass
        public void beforeclass() {
            driver = new FirefoxDriver();
            basePage = new BasePage(); // khởi tạo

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
            // khi đã khai báo và khoiwr tạo
            // bắt đầu dùng được những thuộc tính và phương thức của class đó
            // mở Url
            basePage.openPageURL(driver, "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
            //senkey
            basePage.SenkeyToElement(driver, "//input[@name='username']", "admin123");
            basePage.SenkeyToElement(driver, "//input[@name='password']", "admin123");
            //click button
            basePage.clickToElement(driver, "//button[contains(string(),'Login')]");

            //loadingicon
            Assert.assertTrue(basePage.isLoadingIconDisappear(driver));

            //checkdisplay
            Assert.assertTrue(basePage.isElementDisplay(driver, "//h6[text()='Dashboard']"));


            basePage.clickToElement(driver, "//span[text()='PIM']");
            Assert.assertTrue(basePage.isElementDisplay(driver,"//h6[text()='PIM']"));

            basePage.clickToElement(driver, "//a[text()='Add Employee']");
            Assert.assertTrue(basePage.isLoadingIconDisappear(driver));

            basePage.senkeyToElement(driver,"//input[@name='firstName']",firstname);
            basePage.senkeyToElement(driver,"//input[@name='lastName']",lastname);

            employeeID = basePage.GetElementDomProperty(driver, "//label[text()='Employee Id']//parent::div//following-sibling::div/input" , "value") ;
            Assert.assertTrue(basePage.isLoadingIconDisappear(driver));


            basePage.clickToElement(driver, "//p=[text()='Create Login Details']/following-sibling::div//span");
            basePage.sleepInSecond(5);

            basePage.senkeyToElement(driver,"//label[text()='Username']//parent::div//following-sibling::div/input]",emailaddress);
            basePage.senkeyToElement(driver,"//label[text()='Password']//parent::div//following-sibling::div/input]",password);
            basePage.senkeyToElement(driver,"//label[text()='Confirm Password']//parent::div//following-sibling::div/input]",password);

            basePage.clickToElement(driver, "//button[contains(string(),'Save')]");

            Assert.assertTrue(basePage.isElementDisplay(driver, "//p[text()='Successfully Saved']"));

            basePage.sleepInSecond(5);
            Assert.assertTrue(basePage.isLoadingIconDisappear(driver));


            //KIỂM TRA DỮ LIỆU có giống nhau ko NÊN DÙNG ASSERT
            Assert.assertEquals(basePage.GetElementDomProperty(driver,"//input[@name='firstName']", "value"),firstname);
            Assert.assertEquals(basePage.GetElementDomProperty(driver,"//input[@name='lastName']", "value"),lastname);
            Assert.assertEquals(basePage.GetElementDomProperty(driver,"//label[text()='Employee Id']//parent::div//following-sibling::div/input", "value"),employeeID);


            basePage.clickToElement(driver, "//a[text()='Immigration']");
            basePage.sleepInSecond(5);

            basePage.clickToElement(driver, "//h6[text()='Assigned Immigration Records']//parent::div//button");

            basePage.senkeyToElement(driver,"//label[text()='Number']//parent::div//following-sibling::div/input","0946744488");

            driver.findElement(By.cssSelector(".oxd-textarea--resize-vertical")).sendKeys("Your review has been accepted for moderation");

            basePage.clickToElement(driver, "//button[contains(string(),'Save')]");


            basePage.sleepInSecond(5);
            Assert.assertTrue(basePage.isElementDisplay(driver,"//p[text()='Successfully Saved']"));



            driver.findElement(By.cssSelector(".oxd-icon-button.oxd-table-cell-action-space>i.oxd-icon.bi-pencil-fill")).click();

            //hiển thị nên dùng true
            Assert.assertTrue(basePage.isElementDisplay(driver,"//label[text()='Number']//parent::div//following-sibling::div/input"));

            Assert.assertTrue(driver.findElement(By.cssSelector(".oxd-textarea--resize-vertical")).isDisplayed());

            driver.findElement(By.cssSelector("i.oxd-icon.bi-caret-down-fill.oxd-userdropdown-icon")).click();

            basePage.clickToElement(driver, "//a[text()='Logout']");
            basePage.senkeyToElement(driver, "//input[@name='username']",emailaddress);
            basePage.senkeyToElement(driver, "//input[@name='password']",password);

            basePage.clickToElement(driver, "//button[contains(string(),'Login')]");


            Assert.assertTrue(driver.findElement(By.cssSelector(".oxd-topbar-header-breadcrumb-module")).isDisplayed());

            basePage.clickToElement(driver, "//span[text()='My Info']");
            Assert.assertTrue(basePage.isLoadingIconDisappear(driver));



            Assert.assertEquals(basePage.GetElementDomProperty(driver,"//input[@name='firstName']","value"),firstname);
            Assert.assertEquals(basePage.GetElementDomProperty(driver,"//input[@name='lastName']","value"),lastname);
            Assert.assertEquals(basePage.GetElementDomProperty(driver,"//label[text()='Employee Id']//parent::div//following-sibling::div/input","value"),employeeID);


            Assert.assertTrue(basePage.isElementEnable(driver, "//input[@name='firstName']"));
            Assert.assertTrue(basePage.isElementEnable(driver, "//input[@name='lastName']"));
            Assert.assertFalse(basePage.isElementEnable(driver, "//label[text()='Employee Id']//parent::div//following-sibling::div/input"));

            basePage.clickToElement(driver, "//a[text()='Immigration']");
            Assert.assertTrue(basePage.isLoadingIconDisappear(driver));


            driver.findElement(By.cssSelector("i.oxd-icon.bi-pencil-fill")).click();
            Assert.assertTrue(basePage.isLoadingIconDisappear(driver));

            Assert.assertTrue(basePage.isElementDisplay(driver,"//label[text()='Number']//parent::div//following-sibling::div/input"));
            Assert.assertTrue(driver.findElement(By.cssSelector(".oxd-textarea--resize-vertical")).isDisplayed());

        }
        private Boolean loadingicon() {
            return new WebDriverWait(driver, Duration.ofSeconds(3)).until(ExpectedConditions.invisibilityOfAllElements(driver.findElements(By.cssSelector("oxd-loading-spinner"))));
        }

        @AfterClass
    public void afterclass () {

        }
    String firstname, lastname, fullname, emailaddress, password, employeeID, number;

}
