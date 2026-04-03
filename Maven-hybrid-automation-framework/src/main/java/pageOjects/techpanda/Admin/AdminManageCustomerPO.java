package pageOjects.techpanda.Admin;

import core.BasePage;
import org.openqa.selenium.WebDriver;
import pagesUIs.techpanda.admin.AdminCustomerPageUI;
import pagesUIs.techpanda.admin.AdminLoginPageUI;

public class AdminManageCustomerPO extends BasePage {
    private WebDriver driver ;
    public AdminManageCustomerPO(WebDriver driver) {
        this.driver = driver ;
    }

        public void closeIncomingMessage () {
            waitElementclickable(driver, AdminCustomerPageUI.CLOSE_MESSAGE);
            clickToElement(driver, AdminCustomerPageUI.CLOSE_MESSAGE);
        }
}
