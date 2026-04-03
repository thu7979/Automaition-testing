package pageOjects.orangehrm;

import core.BasePage;
import org.openqa.selenium.WebDriver;
import pageOjects.PageGeneration;
import pageOjects.pageGenerator;
import pagesUIs.orangehrm.EmployeeListUI;

public class EmployeeListPO extends BasePage {
    private WebDriver driver;

    // đay là hàm khởi tạo , class là chữ màu xanh
    public EmployeeListPO (WebDriver driver) {
        this.driver = driver;
    }
    public boolean isPIMdHeadeDisplay() {
      waitElemntVisible(driver, EmployeeListUI.PIM_HEADER);
      return isElementDisplay(driver, EmployeeListUI.PIM_HEADER);
    }

    public AddEmployeePageOject_Screen clickToAddEmployeeButton() {
       waitElementclickable(driver,EmployeeListUI.ADD_EMPLOYEE_BUTTON);
       clickToElement(driver,EmployeeListUI.ADD_EMPLOYEE_BUTTON);
       return PageGeneration.getPage(AddEmployeePageOject_Screen.class,driver);
    }
}
