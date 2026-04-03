package pageOjects.techpanda.Admin;

import core.BasePage;
import org.openqa.selenium.WebDriver;
import pageOjects.PageGeneration;
import pagesUIs.techpanda.admin.AdminLoginPageUI;

public class AdminLoginPO extends BasePage {
    private WebDriver driver ;
    public AdminLoginPO(WebDriver driver) {
        this.driver = driver ;
    }

    public void enterToUserName (String username) {
        waitElemntVisible(driver , AdminLoginPageUI.USERNAME_TEXTBOX);
        senkeyToElement(driver , AdminLoginPageUI.USERNAME_TEXTBOX,username);
    }

    public void enterToPassword (String password) {
        waitElemntVisible(driver , AdminLoginPageUI.PASSWORD);
        senkeyToElement(driver , AdminLoginPageUI.PASSWORD,password);
    }

    public AdminManageCustomerPO clickToLoginButton() {
        waitElementclickable(driver, AdminLoginPageUI.LOGIN_BUTTON);
        clickToElement(driver, AdminLoginPageUI.LOGIN_BUTTON);
        return PageGeneration.getPage(AdminManageCustomerPO.class, driver);
    }
    // chuyen trang mới getpage
}
