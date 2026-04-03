package PageFactory.orangeHRM;

import core.BasePage;
import core.BasePageFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import pagesUIs.orangehrm.AddEmployeeUI;

public class AddEmployeePageOject_Screen extends BasePageFactory {
    private WebDriver driver;

    @FindBy(xpath = "//input[@name='firstName']")
    private WebElement firstName ;

    @FindBy(xpath = "//input[@name='lastName']")
    private WebElement lastNameTextbox ;

    @FindBy(xpath = "//label[text()='Employee Id']//parent::div//following-sibling::div/input")
    private WebElement employeeIDTextbox ;

    @FindBy(xpath = "//span[@class='oxd-switch-input oxd-switch-input--active --label-right']")
    private WebElement loginDetailCheckbox ;

    @FindBy(xpath = "//label[text()='Username']//parent::div//following-sibling::div/input")
    private WebElement userNamTextbox ;

    @FindBy(xpath = "//label[text()='Password']//parent::div//following-sibling::div/input")
    private WebElement passwordTextbox ;

    @FindBy(xpath = "//label[text()='Confirm Password']//parent::div//following-sibling::div/input")
    private WebElement confirmPasswordTextbox ;

    @FindBy(xpath = "//button[contains(string(),'Save')]")
    private WebElement saveButton ;

    @FindBy(xpath = "//p[text()='Successfully Saved']")
    private WebElement succesfullyMessage ;


    // đay là hàm khởi tạo , class là chữ màu xanh
    public AddEmployeePageOject_Screen(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver,this);
    }

    public void enterToFirstNameTextbox(String firstname) {
        waitElemntVisible(driver , firstName);
        senkeyToElement(driver , firstName ,firstname);
    }

    public void enterToLasttNameTextbox(String lastname) {
        waitElemntVisible(driver , lastNameTextbox);
        senkeyToElement(driver , lastNameTextbox,lastname);
    }

    public String getEployeeIDValue() {
        waitElemntVisible(driver,employeeIDTextbox);
        return GetElementDomProperty(driver, employeeIDTextbox,"value");
    }

    public void clickToLoginDetailCheckbox() {
        waitElementclickable(driver , loginDetailCheckbox);
        clickToElement(driver , loginDetailCheckbox);
    }

    public void enterToUserNameTextbox(String emailaddress) {
        waitElemntVisible(driver , userNamTextbox);
        senkeyToElement(driver , userNamTextbox,emailaddress);
    }

    public void enterToPassWordTextbox(String password) {
        waitElemntVisible(driver , passwordTextbox);
        senkeyToElement(driver ,passwordTextbox,password);

    }

    public void enterToConfirmPassWordNameTextbox(String password) {
        waitElemntVisible(driver , confirmPasswordTextbox);
        senkeyToElement(driver , confirmPasswordTextbox,password);
    }

    public void clickToSaveButton() {
        waitElementclickable(driver , saveButton);
        clickToElement(driver , saveButton);
    }

    public boolean isSuccesfullySaveMessageDispay() {
        waitElemntVisible(driver ,succesfullyMessage);
        return isElementDisplay(driver , succesfullyMessage);
    }
}
