package PageFactory.orangeHRM;

import core.BasePage;
import core.BasePageFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;
import pagesUIs.orangehrm.LoginUI;

import java.util.List;

// đây là hàm
public class LoginPageOject extends BasePageFactory {

    //kởi tạo 1 web driver
    // tự đông tạo từ driver , click chọn generate
    private WebDriver driver ;

    // gắn những annotations (chỉ dẫn) cho các biến này
    @FindBy(how = How.XPATH , using = "//input[@name='username']" )
    private WebElement UsernameTextbox ;

    @FindBy (xpath = "//input[@name='password']" )
    private WebElement PasswordTextbox ;

    @FindBy(xpath = "//button[contains(string(),'Login')]")
    private WebElement LoginButton ;


    // đay là hàm khởi tạo , class là chữ màu xanh
    public LoginPageOject(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);

    }


    public void enterToUsernameTextbox(String userName ) {
        // gọi hàm trong BasePage ra tránh viết đi viết lại
        // wait xong mới cho senkey
        waitElemntVisible(driver, UsernameTextbox);
        senkeyToElement(driver,UsernameTextbox ,userName);
    }

    public void enterToPasswordTextbox(String password) {
      waitElemntVisible(driver, PasswordTextbox);
      senkeyToElement(driver,PasswordTextbox,password);
    }

    public void clickToLoginButton() {
     waitElementclickable(driver, LoginButton);
     clickToElement(driver , LoginButton);
    }
}
