package pageOjects.orangehrm;

import core.BasePage;
import org.openqa.selenium.WebDriver;
import pageOjects.PageGeneration;
import pageOjects.pageGenerator;
import pagesUIs.orangehrm.LoginUI;

// đây là hàm
public class LoginPageOject extends BasePage {

    //kởi tạo 1 web driver
    // tự đông tạo từ driver , click chọn generate
    private WebDriver driver ;

    // đay là hàm khởi tạo , class là chữ màu xanh
    public LoginPageOject(WebDriver driver) {
        this.driver = driver;
    }

    //hàm khoiwr tạo - contructor method
    // đây là 1 hàm mà nó sẽ được gọi toiws đầu tiên khi class này new lên
    // khi mình không tự define 1 hamf khởi tạo , thif trình bien dịch tạo ra 1 hàm khởi tạo rỗng
    // hàm khởi bắt buộc cùng tên với class
    // hàm khỏi tạo không có kiểu trả về
    // 1 class có thể có 1 hoặc nhiều hàm khởi tạo cho các mục đích khác nhau


    public void enterToUsernameTextbox(String userName ) {
        // gọi hàm trong BasePage ra tránh viết đi viết lại
        // wait xong mới cho senkey
        waitElemntVisible(driver, LoginUI.USERNAME_TEXTBOX);
        senkeyToElement(driver, LoginUI.USERNAME_TEXTBOX,userName);

    }

    public void enterToPasswordTextbox(String password) {
      waitElemntVisible(driver, LoginUI.PASSWORD_TEXTBOX);
      senkeyToElement(driver, LoginUI.PASSWORD_TEXTBOX,password);
    }

    public DashboardPageOject clickToLoginButton() {
     waitElementclickable(driver, LoginUI.LOGIN_BUTTON);
     clickToElement(driver , LoginUI.LOGIN_BUTTON);
     return PageGeneration.getPage(DashboardPageOject.class ,driver);
    }
}
