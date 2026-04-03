package techpanda;

import core.Basetest;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import pageOjects.PageGeneration;
import pageOjects.techpanda.Admin.AdminLoginPO;
import pageOjects.techpanda.Admin.AdminManageCustomerPO;
import pageOjects.techpanda.Admin.AdminOrderPO;
import pageOjects.techpanda.User.UserHome_PagePO;
import pageOjects.techpanda.User.UserLoginPO;
import pageOjects.techpanda.User.UserMyaccountPO;

public class Level_09_Page_URL_III_2Browser extends Basetest {
    private WebDriver userdriver, adminDriver;
    private  String userWindownID , admindWindonwID ;

    @Parameters({"browser", "UserURL", "AdminURL"})
    @BeforeClass
    public void beforeclass(String browserName, String UserURL ,String AdminURL ) {
        // gọi hamf ra để sử dụng

        // session - 1 user
        userdriver = getBrowserDriver(browserName, UserURL); // đã them url tại đây và không cần add ở dưới testcase nữa
        // user driver đc new lên thì sẽ khoiwr tạo ra trang này
        userHomePagePO = PageGeneration.getPage(UserHome_PagePO.class, userdriver);

        // session - 2 admin
        adminDriver = getBrowserDriver(browserName, AdminURL); // đã them url tại đây và không cần add ở dưới testcase nữa
        adminLoginPO = PageGeneration.getPage(AdminLoginPO.class, adminDriver);
    }

    // 2 session khác nhau là 1 thănng private
    @Test
    public void TC_01_Navigation_1_No_LogOut() {

        // session - 1 user
        userLoginPO = userHomePagePO.openMyAccountPage();
        userLoginPO.enterToEmailAddess("thuddang1908@gmail.com");
        userLoginPO.UserenterToPassword("123123");
        userMyaccountPO = userLoginPO.clickLoginButton();


        // session - 2 admin
        adminLoginPO.enterToUserName("user01");
        adminLoginPO.enterToPassword("guru99com");
        adminManageCustomerPO = adminLoginPO.clickToLoginButton();
        adminManageCustomerPO.closeIncomingMessage();
        adminOrderPO = adminManageCustomerPO.openOderPage(adminDriver);
        //..


        // session - 1 user
        userHomePagePO = userMyaccountPO.LogOutAccount(userdriver);
        userLoginPO = userHomePagePO.openMyAccountPage();
        userLoginPO.enterToEmailAddess("thuddang1908@gmail.com");
        userLoginPO.UserenterToPassword("123123");
        userMyaccountPO = userLoginPO.clickLoginButton();

        // session - 2 admin
        adminLoginPO = adminOrderPO.LogoutAdminAccount(adminDriver);
        adminLoginPO.enterToUserName("user01");
        adminLoginPO.enterToPassword("guru99com");
        adminManageCustomerPO = adminLoginPO.clickToLoginButton();
        adminManageCustomerPO.closeIncomingMessage();
        adminOrderPO = adminManageCustomerPO.openOderPage(adminDriver);
    }


    @AfterClass
    public void afterclass() {
        userdriver.quit();
        adminDriver.quit();
    }
    private UserLoginPO userLoginPO ;
    private UserHome_PagePO userHomePagePO ;
    private UserMyaccountPO userMyaccountPO ;
    private AdminLoginPO adminLoginPO ;
    private AdminManageCustomerPO adminManageCustomerPO ;
    private AdminOrderPO adminOrderPO ;

}
