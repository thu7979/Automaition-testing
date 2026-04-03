package PageFactory.orangeHRM;

import core.BasePageFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PersonalDetailPO extends BasePageFactory {
    private WebDriver driver;

    @FindBy (xpath = "//input[@name='firstName']" )
    private WebElement firstNameTextbox ;

    @FindBy (xpath = "//input[@name='lastName']" )
    private WebElement LasttNameTextbox ;

    @FindBy (xpath = "//label[text()='Employee Id']//parent::div//following-sibling::div/input" )
    private WebElement EmployeeIDTextbox ;


    // đay là hàm khởi tạo , class là chữ màu xanh
    public PersonalDetailPO(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver , this);
    }

    public String getFirstNameTextBoxValue() {
       waitElemntVisible(driver ,firstNameTextbox);
      return GetElementDomProperty(driver ,firstNameTextbox,"value");
    }

    public String getLastNameTextBoxValue() {
        waitElemntVisible(driver , LasttNameTextbox);
      return GetElementDomProperty(driver, LasttNameTextbox,"value");
    }

    public String getEmployeeTextBoxValue() {
        waitElemntVisible(driver , EmployeeIDTextbox);
        return GetElementDomProperty(driver , EmployeeIDTextbox,"value")  ;
    }
}
