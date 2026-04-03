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

public class Level_02_BasePage_3 extends BasePage {
       private WebDriver driver;
       //extends xong chỉ gọi hàm ra dùng kh caanf khai báo nữa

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
        public void TC_01_orangeHRM()  {
            // khi đã khai báo và khoiwr tạo
            // bắt đầu dùng được những thuộc tính và phương thức của class đó
            // mở Url
            openPageURL(driver, "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
            //senkey
            SenkeyToElement(driver, "//input[@name='username']", "admin123");
            SenkeyToElement(driver, "//input[@name='password']", "admin123");
            //click button
            clickToElement(driver, "//button[contains(string(),'Login')]");

            //loadingicon
            Assert.assertTrue(isLoadingIconDisappear(driver));

            //checkdisplay
            Assert.assertTrue(isElementDisplay(driver, "//h6[text()='Dashboard']"));


            clickToElement(driver, "//span[text()='PIM']");
            Assert.assertTrue(isElementDisplay(driver,"//h6[text()='PIM']"));

            clickToElement(driver, "//a[text()='Add Employee']");
            Assert.assertTrue(isLoadingIconDisappear(driver));

            senkeyToElement(driver,"//input[@name='firstName']",firstname);
            senkeyToElement(driver,"//input[@name='lastName']",lastname);

            employeeID = GetElementDomProperty(driver, "//label[text()='Employee Id']//parent::div//following-sibling::div/input" , "value") ;
            Assert.assertTrue(isLoadingIconDisappear(driver));


            clickToElement(driver, "//p=[text()='Create Login Details']/following-sibling::div//span");
            sleepInSecond(5);

            senkeyToElement(driver,"//label[text()='Username']//parent::div//following-sibling::div/input]",emailaddress);
            senkeyToElement(driver,"//label[text()='Password']//parent::div//following-sibling::div/input]",password);
            senkeyToElement(driver,"//label[text()='Confirm Password']//parent::div//following-sibling::div/input]",password);

            clickToElement(driver, "//button[contains(string(),'Save')]");

            Assert.assertTrue(isElementDisplay(driver, "//p[text()='Successfully Saved']"));

            sleepInSecond(5);
            Assert.assertTrue(isLoadingIconDisappear(driver));


            //KIỂM TRA DỮ LIỆU có giống nhau ko NÊN DÙNG ASSERT
            Assert.assertEquals(GetElementDomProperty(driver,"//input[@name='firstName']", "value"),firstname);
            Assert.assertEquals(GetElementDomProperty(driver,"//input[@name='lastName']", "value"),lastname);
            Assert.assertEquals(GetElementDomProperty(driver,"//label[text()='Employee Id']//parent::div//following-sibling::div/input", "value"),employeeID);


            clickToElement(driver, "//a[text()='Immigration']");
            sleepInSecond(5);

            clickToElement(driver, "//h6[text()='Assigned Immigration Records']//parent::div//button");

            senkeyToElement(driver,"//label[text()='Number']//parent::div//following-sibling::div/input","0946744488");

            driver.findElement(By.cssSelector(".oxd-textarea--resize-vertical")).sendKeys("Your review has been accepted for moderation");

            clickToElement(driver, "//button[contains(string(),'Save')]");


            sleepInSecond(5);
            Assert.assertTrue(isElementDisplay(driver,"//p[text()='Successfully Saved']"));



            driver.findElement(By.cssSelector(".oxd-icon-button.oxd-table-cell-action-space>i.oxd-icon.bi-pencil-fill")).click();

            //hiển thị nên dùng true
            Assert.assertTrue(isElementDisplay(driver,"//label[text()='Number']//parent::div//following-sibling::div/input"));

            Assert.assertTrue(driver.findElement(By.cssSelector(".oxd-textarea--resize-vertical")).isDisplayed());

            driver.findElement(By.cssSelector("i.oxd-icon.bi-caret-down-fill.oxd-userdropdown-icon")).click();

            clickToElement(driver, "//a[text()='Logout']");
            senkeyToElement(driver, "//input[@name='username']",emailaddress);
            senkeyToElement(driver, "//input[@name='password']",password);

            clickToElement(driver, "//button[contains(string(),'Login')]");


            Assert.assertTrue(driver.findElement(By.cssSelector(".oxd-topbar-header-breadcrumb-module")).isDisplayed());

            clickToElement(driver, "//span[text()='My Info']");
            Assert.assertTrue(isLoadingIconDisappear(driver));



            Assert.assertEquals(GetElementDomProperty(driver,"//input[@name='firstName']","value"),firstname);
            Assert.assertEquals(GetElementDomProperty(driver,"//input[@name='lastName']","value"),lastname);
            Assert.assertEquals(GetElementDomProperty(driver,"//label[text()='Employee Id']//parent::div//following-sibling::div/input","value"),employeeID);


            Assert.assertTrue(isElementEnable(driver, "//input[@name='firstName']"));
            Assert.assertTrue(isElementEnable(driver, "//input[@name='lastName']"));
            Assert.assertFalse(isElementEnable(driver, "//label[text()='Employee Id']//parent::div//following-sibling::div/input"));

            clickToElement(driver, "//a[text()='Immigration']");
            Assert.assertTrue(isLoadingIconDisappear(driver));


            driver.findElement(By.cssSelector("i.oxd-icon.bi-pencil-fill")).click();
            Assert.assertTrue(isLoadingIconDisappear(driver));

            Assert.assertTrue(isElementDisplay(driver,"//label[text()='Number']//parent::div//following-sibling::div/input"));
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
