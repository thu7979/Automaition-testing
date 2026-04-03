package pageOjects.techpanda.User;

import core.BasePage;
import org.openqa.selenium.WebDriver;
import pageOjects.PageGeneration;
import pagesUIs.techpanda.user.UserLoginPageUI;

public class UserLoginPO extends BasePage {
    private WebDriver driver ;
    public UserLoginPO(WebDriver driver) {
        this.driver = driver;}

    public void enterToEmailAddess (String emailaddress) {
        waitElemntVisible(driver , UserLoginPageUI.EMAIL_ADDRESS_TEXTBOX);
        senkeyToElement(driver, UserLoginPageUI.EMAIL_ADDRESS_TEXTBOX,emailaddress);
    }
    public void UserenterToPassword (String password) {
        waitElemntVisible(driver , UserLoginPageUI.PASSWORD_TEXTBOX);
        senkeyToElement(driver, UserLoginPageUI.PASSWORD_TEXTBOX,password);
    }

    public UserMyaccountPO clickLoginButton () {
        waitElementclickable(driver , UserLoginPageUI.LOGIN_BUTTON);
        clickToElement(driver, UserLoginPageUI.LOGIN_BUTTON);
        accecptToAlert(driver);
        return PageGeneration.getPage(UserMyaccountPO.class ,driver);
    }
}

