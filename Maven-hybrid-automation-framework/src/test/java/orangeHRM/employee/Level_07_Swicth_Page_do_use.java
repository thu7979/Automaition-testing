package orangeHRM.employee;

import core.Basetest;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import pageOjects.PageGeneration;
import pageOjects.orangehrm.*;
import pageOjects.orangehrm.myInfor.ContactDetailsPO;
import pageOjects.orangehrm.myInfor.DependentPO;
import pageOjects.orangehrm.myInfor.JobPO;
import pageOjects.orangehrm.myInfor.PersonalDetailPO;

import java.util.Random;

public class Level_07_Swicth_Page_do_use extends Basetest {
    private static final Logger log = LoggerFactory.getLogger(Level_07_Swicth_Page_do_use.class);
    private WebDriver driver;

    private LoginPageOject loginpage ;
    private AddEmployeePageOject_Screen addEmployeePage ;
    private EmployeeListPO employeePage ;
    private DashboardPageOject dashboardPage ;
    private PersonalDetailPO personPage ;
    private ContactDetailsPO contactDetailsPage ;
    private JobPO JobPage ;
    private DependentPO DenpendentPage ;

    private String adminUserName , adminPassword ;

    String firstname, lastname, fullname, emailaddress, password,  employeeID;

    // lấy được nhiều biến

    @Parameters({"browser", "URL"})
    @BeforeClass
    public void beforeclass(String browserName, String URL) {
        // gọi hamf ra để sử dụng
        driver = getBrowserDriver(browserName, URL); // đã them url tại đây và không cần add ở dưới testcase nữa


        adminUserName = "DuythuAutomation" ;
        adminPassword = "Duythu567@@";
        firstname = "dangthuduy" + new Random().nextInt(99);
        lastname = "Thu";
        fullname = firstname + " " + lastname;
        emailaddress = "dangduy123" + getRamdomNumber() + "@hotmail.com"; // đây là hàn random email để kh bị lập lại
        password = "Duythu567@@";

        //  khởi tạo trang login
        loginpage = PageGeneration.getPage(LoginPageOject.class, driver);
        // khỏi tạo contructor
    }


    @Test
    public void TC_01_orangeHRM() {
        loginpage.enterToUsernameTextbox(adminUserName);
        loginpage.enterToPasswordTextbox(adminPassword);
        dashboardPage = loginpage.clickToLoginButton();



        // sau khi xong login thì qa màn hình khác , thì sẽ khởi tạo lại màn hình đó

        Assert.assertTrue(dashboardPage.isLoadingIconDisappear(driver));
        Assert.assertTrue(dashboardPage.isDashboardHeadeDisplay());
        employeePage = dashboardPage.clickPIMModul();

        //ở bấm xong qa trang khác nên khởi tạo tiếp

        Assert.assertTrue(employeePage.isLoadingIconDisappear(driver));
        Assert.assertTrue(employeePage.isPIMdHeadeDisplay());
        addEmployeePage = employeePage.clickToAddEmployeeButton();


        //click ở trên qa trang khác nên khởi tạo tiếp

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
        personPage = PageGeneration.getPage(PersonalDetailPO.class,driver) ;

        Assert.assertTrue(personPage.isLoadingIconDisappear(driver));
        Assert.assertTrue(personPage.isLoadingIconDisappear(driver));

        Assert.assertEquals(personPage.getFirstNameTextBoxValue(), firstname);
        Assert.assertEquals(personPage.getLastNameTextBoxValue(), lastname);
        Assert.assertEquals(personPage.getEmployeeTextBoxValue(), employeeID);


    }
    @Test
    public void TC_02_Switch_Page() {

        // personnal => contact details
        contactDetailsPage = personPage.openContactDetailsPage(driver);

        // contact details => Job
        JobPage = contactDetailsPage.openJobPage (driver) ;

        // Job => Dependent
        DenpendentPage = JobPage.openDependentPage(driver) ;

        // Dependent => personal
        personPage = DenpendentPage.openPersonalPage (driver) ;

    }

//    @AfterClass
//    public void afterclass() {
//        driver.quit();
//    }
}
