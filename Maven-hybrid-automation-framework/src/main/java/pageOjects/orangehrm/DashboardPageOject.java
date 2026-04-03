package pageOjects.orangehrm;

import core.BasePage;
import org.openqa.selenium.WebDriver;
import pageOjects.PageGeneration;
import pageOjects.pageGenerator;
import pagesUIs.orangehrm.DashboardUI;

public class DashboardPageOject extends BasePage {
    private WebDriver driver;

    // đay là hàm khởi tạo , class là chữ màu xanh
    public DashboardPageOject (WebDriver driver) {
        this.driver = driver;
    }

    public boolean isDashboardHeadeDisplay() {
      waitElemntVisible(driver,DashboardUI.DASHBOARD_HEADER);
     return isElementDisplay(driver,DashboardUI.DASHBOARD_HEADER);

    }

    public EmployeeListPO clickPIMModul() {
        //truoc khi click,chexbox,radio , link phai wait click
        //truoc khi senkey , / gettext / get attribute / is display waitvisible
       waitElementclickable(driver, DashboardUI.PIM_MODULE);
       clickToElement(driver, DashboardUI.PIM_MODULE);
       return PageGeneration.getPage(EmployeeListPO.class,driver);
    }
}
