package pageOjects.orangehrm.myInfor;

import core.BasePage;
import org.openqa.selenium.WebDriver;
import pagesUIs.orangehrm.myInfor.MyInforPageUI;
import pagesUIs.orangehrm.myInfor.PersonaldetailUI;


public class PersonalDetailPO extends MyInforPO {
    private WebDriver driver;

    // đay là hàm khởi tạo , class là chữ màu xanh
    public PersonalDetailPO(WebDriver driver) {
        super(driver);
        this.driver = driver;
    }

    public String getFirstNameTextBoxValue() {
       waitElementPrecent(driver , PersonaldetailUI.FIRSTNAME_TEXTBOX);
      return GetElementDomProperty(driver , PersonaldetailUI.FIRSTNAME_TEXTBOX,"value");
    }

    public String getLastNameTextBoxValue() {
       waitElementPrecent(driver , PersonaldetailUI.LASTNAME_TEXTBOX);
      return GetElementDomProperty(driver, PersonaldetailUI.LASTNAME_TEXTBOX,"value");
    }

    public String getEmployeeTextBoxValue() {
        waitElementPrecent(driver , PersonaldetailUI.EMPLOYEE_ID_TEXTBOX);
        return GetElementDomProperty(driver , PersonaldetailUI.EMPLOYEE_ID_TEXTBOX,"value")  ;
    }
}
