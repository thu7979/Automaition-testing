package orangeHRM.employee;

import core.Basetest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import pageOjects.orangehrm.*;
import pageOjects.orangehrm.myInfor.PersonalDetailPO;

import java.time.Duration;
import java.util.Random;

public class Level_06_PageGenerator_1 extends Basetest {
    private static final Logger log = LoggerFactory.getLogger(Level_06_PageGenerator_1.class);
    private WebDriver driver;

    private LoginPageOject loginpage ;
    private AddEmployeePageOject_Screen addEmployeePage ;
    private EmployeeListPO employeePage ;
    private DashboardPageOject dashboardPage ;
    private PersonalDetailPO personPage ;

    private String adminUserName , adminPassword ;

    String firstname, lastname, fullname, emailaddress, password,  employeeID;

    // lấy được nhiều biến

    @Parameters({"browser", "URL"})
    @BeforeClass
    public void beforeclass(String browserName, String URL) {
        // gọi hamf ra để sử dụng
        driver = getBrowserDriver(browserName, URL); // đã them url tại đây và không cần add ở dưới testcase nữa


        adminUserName = "Admin" ;
        adminPassword = "admin123";
        firstname = "dangthuduy" + new Random().nextInt(99);
        lastname = "Thu";
        fullname = firstname + " " + lastname;
        emailaddress = "dangduy123" + getRamdomNumber() + "@hotmail.com"; // đây là hàn random email để kh bị lập lại
        password = "Duythu567@@";

        //  khởi tạo trang login
        loginpage = new LoginPageOject(driver);
        // khỏi tạo contructor
    }


    @Test
    public void TC_01_orangeHRM() {
        loginpage.enterToUsernameTextbox(adminUserName);
        loginpage.enterToPasswordTextbox(adminPassword);
        loginpage.clickToLoginButton();
        Assert.assertTrue(loginpage.isLoadingIconDisappear(driver));


        // sau khi xong login thì qa màn hình khác , thì sẽ khởi tạo lại màn hình đó
        dashboardPage = new DashboardPageOject(driver);
        Assert.assertTrue(dashboardPage.isLoadingIconDisappear(driver));
        Assert.assertTrue(dashboardPage.isDashboardHeadeDisplay());
        dashboardPage.clickPIMModul();

        //ở bấm xong qa trang khác nên khởi tạo tiếp
        employeePage = new EmployeeListPO(driver);
        Assert.assertTrue(employeePage.isLoadingIconDisappear(driver));
        Assert.assertTrue(employeePage.isPIMdHeadeDisplay());
        employeePage.clickToAddEmployeeButton();


        //click ở trên qa trang khác nên khởi tạo tiếp
        addEmployeePage = new AddEmployeePageOject_Screen(driver);
        Assert.assertTrue(addEmployeePage.isLoadingIconDisappear(driver));
        Assert.assertTrue(employeePage.isPIMdHeadeDisplay());
        addEmployeePage.enterToFirstNameTextbox(firstname);
        addEmployeePage.enterToLasttNameTextbox(lastname);

        employeeID = addEmployeePage.getEployeeIDValue();
        Assert.assertTrue(addEmployeePage.isLoadingIconDisappear(driver));

        addEmployeePage.clickToLoginDetailCheckbox();
        addEmployeePage.enterToUserNameTextbox(emailaddress);
        addEmployeePage.enterToPassWordTextbox(password);
        addEmployeePage.enterToConfirmPassWordNameTextbox(password);
        addEmployeePage.clickToSaveButton();
        addEmployeePage.sleepInSecond(2);
        Assert.assertTrue(addEmployeePage.isSuccesfullySaveMessageDispay());



        //click save xong qa màn hình pernal detail
        personPage = new PersonalDetailPO(driver);

        Assert.assertTrue(personPage.isLoadingIconDisappear(driver));
        Assert.assertTrue(personPage.isLoadingIconDisappear(driver));

        Assert.assertEquals(personPage.getFirstNameTextBoxValue(), firstname);
        Assert.assertEquals(personPage.getLastNameTextBoxValue(), lastname);
        Assert.assertEquals(personPage.getEmployeeTextBoxValue(), employeeID);


    }

    private Boolean loadingicon() {
        return new WebDriverWait(driver, Duration.ofSeconds(3)).until(ExpectedConditions.invisibilityOfAllElements(driver.findElements(By.cssSelector("oxd-loading-spinner"))));
    }

//    @AfterClass
//    public void afterclass() {
//        driver.quit();
//    }
}
