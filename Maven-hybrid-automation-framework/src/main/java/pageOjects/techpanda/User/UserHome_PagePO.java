package pageOjects.techpanda.User;

import core.BasePage;
import org.openqa.selenium.WebDriver;
import pageOjects.PageGeneration;
import pagesUIs.techpanda.user.UserHomePageUI;

public class UserHome_PagePO extends BasePage {
    private WebDriver driver;

    public UserHome_PagePO(WebDriver driver) {
        this.driver = driver;
    }

    public UserLoginPO openMyAccountPage() {
        waitElementclickable(driver, UserHomePageUI.MY_ACCOUNT_FOOTER);
        clickToElement(driver,UserHomePageUI.MY_ACCOUNT_FOOTER);
        return PageGeneration.getPage(UserLoginPO.class, driver);
    }
}
