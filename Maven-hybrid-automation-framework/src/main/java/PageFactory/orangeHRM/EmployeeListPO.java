package PageFactory.orangeHRM;

import core.BasePage;
import core.BasePageFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import pagesUIs.orangehrm.EmployeeListUI;

public class EmployeeListPO extends BasePageFactory {
    private WebDriver driver;

    @FindBy (xpath = "//span[text()='PIM']")
    private WebElement pimHeader ;

    @FindBy (xpath = "//a[text()='Add Employee']")
    private WebElement addEmployeeButton ;

    // đay là hàm khởi tạo , class là chữ màu xanh
    public EmployeeListPO (WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver,this);
    }
    public boolean isPIMdHeadeDisplay() {
      waitElemntVisible(driver, pimHeader);
      return isElementDisplay(driver, pimHeader);
    }

    public void clickToAddEmployeeButton() {
       waitElementclickable(driver,addEmployeeButton);
       clickToElement(driver,addEmployeeButton);
    }
}
