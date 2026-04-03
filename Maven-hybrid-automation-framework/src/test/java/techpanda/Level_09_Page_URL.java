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

public class Level_09_Page_URL extends Basetest {
    private WebDriver driver;
    private String UserURL , AdminURL ;

    @Parameters({"browser", "UserURL", "AdminURL"})
    @BeforeClass
    public void beforeclass(String browserName, String UserURL ,String AdminURL ) {
        // gọi hamf ra để sử dụng
        driver = getBrowserDriver(browserName, UserURL); // đã them url tại đây và không cần add ở dưới testcase nữa

        this.UserURL = UserURL ;
        this.AdminURL = AdminURL ;

        //  khởi tạo trang home
        // user driver đc new lên thì sẽ khoiwr tạo ra trang này
        userHomePagePO = PageGeneration.getPage(UserHome_PagePO.class, driver);
    }


    public void TC_01_Navigation_1_No_LogOut() {
        userLoginPO = userHomePagePO.openMyAccountPage();
        userLoginPO.enterToEmailAddess("thuddang1908@gmail.com");
        userLoginPO.UserenterToPassword("123123");
        userMyaccountPO = userLoginPO.clickLoginButton();


        // User to admin
        adminLoginPO = userMyaccountPO.openAdminPage(driver , AdminURL);

        adminLoginPO.enterToUserName("user01");
        adminLoginPO.enterToPassword("guru99com");
        adminManageCustomerPO = adminLoginPO.clickToLoginButton();
        adminManageCustomerPO.closeIncomingMessage();
        adminOrderPO = adminManageCustomerPO.openOderPage(driver);
        //..

        //Admin to user
        // bất kì 1 page nào ở bên user site ở url của trang admin qua đều đc

        userHomePagePO = adminManageCustomerPO.openUserPage(driver, UserURL);




    }
        @Test
        public void TC_02_Navigation_2_LogOut() {
            userLoginPO = userHomePagePO.openMyAccountPage();
            userLoginPO.enterToEmailAddess("thuddang1908@gmail.com");
            userLoginPO.UserenterToPassword("123123");
            userMyaccountPO = userLoginPO.clickLoginButton();

            userHomePagePO = userMyaccountPO.LogOutAccount(driver) ;
            // User to admin
            adminLoginPO = userHomePagePO.openAdminPage(driver , AdminURL);

            adminLoginPO.enterToUserName("user01");
            adminLoginPO.enterToPassword("guru99com");
            adminManageCustomerPO = adminLoginPO.clickToLoginButton();

            // tại cái page nào nó cũng logout được nên phải để trong basepage

            adminManageCustomerPO.closeIncomingMessage();
            adminOrderPO = adminManageCustomerPO.openOderPage(driver);
            //..

            //Admin to user
            // bất kì 1 page nào ở bên user site ở url của trang admin qua đều đc

           adminLoginPO = adminOrderPO.LogoutAdminAccount(driver) ;

            userHomePagePO = adminOrderPO.openUserPage(driver, UserURL);


        }

    @AfterClass
    public void afterclass() {
        driver.quit();
    }
    private UserLoginPO userLoginPO ;
    private UserHome_PagePO userHomePagePO ;
    private UserMyaccountPO userMyaccountPO ;
    private AdminLoginPO adminLoginPO ;
    private AdminManageCustomerPO adminManageCustomerPO ;
    private AdminOrderPO adminOrderPO ;

}
