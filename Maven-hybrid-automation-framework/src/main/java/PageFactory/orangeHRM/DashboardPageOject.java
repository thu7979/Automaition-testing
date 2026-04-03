package PageFactory.orangeHRM;

import core.BasePage;
import core.BasePageFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import pagesUIs.orangehrm.DashboardUI;

public class DashboardPageOject extends BasePageFactory {
    private WebDriver driver;

    @FindBy (xpath = "//h6[text()='Dashboard']" )
    private WebElement dashBoardHeader ;

    @FindBy (xpath = "//span[text()='PIM']" )
    private WebElement PimModule ;

    // đay là hàm khởi tạo , class là chữ màu xanh
    public DashboardPageOject (WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver,this);
    }

    public boolean isDashboardHeadeDisplay() {
      waitElemntVisible(driver,dashBoardHeader);
     return isElementDisplay(driver,dashBoardHeader);

    }

    public void clickPIMModul() {
        //truoc khi click,chexbox,radio , link phai wait click
        //truoc khi senkey , / gettext / get attribute / is display waitvisible
       waitElementclickable(driver, PimModule);
       clickToElement(driver, PimModule);
    }
}
