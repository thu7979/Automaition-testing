package techpanda;

import core.Basetest;
import org.openqa.selenium.WebDriver;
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

public class Level_09_Page_URL_II_1browser_2tabOrWindown extends Basetest {
    private WebDriver driver;
    private String UserURL , AdminURL ;
    private  String userWindownID , admindWindonwID ;

    @Parameters({"browser", "UserURL", "AdminURL"})
    @BeforeClass
    public void beforeclass(String browserName, String UserURL ,String AdminURL ) {
        // gọi hamf ra để sử dụng
        driver = getBrowserDriver(browserName, UserURL); // đã them url tại đây và không cần add ở dưới testcase nữa

        this.UserURL = UserURL ;
        this.AdminURL = AdminURL ;

        // user driver đc new lên thì sẽ khoiwr tạo ra trang này
        //  khởi tạo trang home
        userHomePagePO = PageGeneration.getPage(UserHome_PagePO.class, driver);
    }

    @Test
    public void TC_01_Navigation_1_No_LogOut() {

        userLoginPO = userHomePagePO.openMyAccountPage();
        userLoginPO.enterToEmailAddess("thuddang1908@gmail.com");
        userLoginPO.UserenterToPassword("123123");
        userMyaccountPO = userLoginPO.clickLoginButton();

        // get id page user
        userWindownID = userMyaccountPO.getCurrentWindownID(driver);



        // khi switch qa nhưng hàm này nó sẽ trả về trang admin nhưng nếu trường hợp nó đã login sẵn thì mình nên khởi tạo lại trang login
        userMyaccountPO.switchToWindowbyWindown(driver,AdminURL);


        // khởi tạo trang login
        adminLoginPO = PageGeneration.getPage(AdminLoginPO.class, driver);
        // get id page Admin
        admindWindonwID = adminLoginPO.getCurrentWindownID(driver) ;

        adminLoginPO.enterToUserName("user01");
        adminLoginPO.enterToPassword("guru99com");
        adminManageCustomerPO = adminLoginPO.clickToLoginButton();
        adminManageCustomerPO.closeIncomingMessage();
        adminOrderPO = adminManageCustomerPO.openOderPage(driver);
        //..

        // nhảy về tab chứa trang user
        // hàm switch windown id , nó ngược nên muốn switch về trang nào , phải bỏ id ngược lại
        adminOrderPO.Switch_Window_ID(driver , admindWindonwID );

        // nhảy về user page thì thằng Myaccount sẽ chạy tiê

        userHomePagePO = userMyaccountPO.LogOutAccount(driver);

        // nhảy qa tab chưa trang admin
        userHomePagePO.Switch_Window_ID(driver,userWindownID);

        adminLoginPO= adminOrderPO.LogoutAdminAccount(driver);

    }


//    @AfterClass
////    public void afterclass() {
////        driver.quit();
////    }
    private UserLoginPO userLoginPO ;
    private UserHome_PagePO userHomePagePO ;
    private UserMyaccountPO userMyaccountPO ;
    private AdminLoginPO adminLoginPO ;
    private AdminManageCustomerPO adminManageCustomerPO ;
    private AdminOrderPO adminOrderPO ;

}
