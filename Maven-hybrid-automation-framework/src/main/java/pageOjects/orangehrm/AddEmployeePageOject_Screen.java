package pageOjects.orangehrm;

import core.BasePage;
import org.openqa.selenium.WebDriver;
import pageOjects.orangehrm.myInfor.PersonalDetailPO;
import pagesUIs.orangehrm.AddEmployeeUI;

public class AddEmployeePageOject_Screen extends BasePage {
    private WebDriver driver;

    // đay là hàm khởi tạo , class là chữ màu xanh
    public AddEmployeePageOject_Screen(WebDriver driver) {
        this.driver = driver;
    }

    public void enterToFirstNameTextbox(String firstname) {
        waitElemntVisible(driver , AddEmployeeUI.FIRSTNAME_TEXTBOX);
        senkeyToElement(driver , AddEmployeeUI.FIRSTNAME_TEXTBOX,firstname);
    }

    public void enterToLasttNameTextbox(String lastname) {
        waitElemntVisible(driver , AddEmployeeUI.LASTNAME_TEXTBOX);
        senkeyToElement(driver , AddEmployeeUI.LASTNAME_TEXTBOX,lastname);
    }

    public String getEployeeIDValue() {
        waitElementPrecent(driver,AddEmployeeUI.EMPLOYEE_ID_TEXTBOX);
     return GetElementDomProperty(driver, AddEmployeeUI.EMPLOYEE_ID_TEXTBOX,"value");
    }

    public void clickToLoginDetailCheckbox() {
        waitElementclickable(driver , AddEmployeeUI.CREATE_LOGIN_DETAIL_CHECKBOX);
        clickToElement(driver , AddEmployeeUI.CREATE_LOGIN_DETAIL_CHECKBOX);
    }

    public void enterToUserNameTextbox(String emailaddress) {
        waitElemntVisible(driver , AddEmployeeUI.USERNAME_TEXTBOX);
        senkeyToElement(driver , AddEmployeeUI.USERNAME_TEXTBOX,emailaddress);
    }

    public void enterToPassWordTextbox(String password) {
        waitElemntVisible(driver , AddEmployeeUI.PASSWORD_TEXTBOX);
        senkeyToElement(driver , AddEmployeeUI.PASSWORD_TEXTBOX,password);

    }

    public void enterToConfirmPassWordNameTextbox(String password) {
        waitElemntVisible(driver , AddEmployeeUI.CONFIRM_PASSWORD_TEXTBOX);
        senkeyToElement(driver , AddEmployeeUI.CONFIRM_PASSWORD_TEXTBOX,password);
    }

    public PersonalDetailPO clickToSaveButton() {
        waitElementclickable(driver , AddEmployeeUI.SAVE_BUTTON);
        clickToElement(driver , AddEmployeeUI.SAVE_BUTTON);
        return new PersonalDetailPO(driver);
    }

    public boolean isSuccesfullySaveMessageDispay() {
        waitElemntVisible(driver , AddEmployeeUI.SUCCESSFULLY);
       return isElementDisplay(driver , AddEmployeeUI.SUCCESSFULLY);
    }


}
