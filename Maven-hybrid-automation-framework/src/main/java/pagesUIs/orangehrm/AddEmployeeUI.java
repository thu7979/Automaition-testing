package pagesUIs.orangehrm;

public class AddEmployeeUI {
    public static final String FIRSTNAME_TEXTBOX = "xpath=//input[@name='firstName']" ;
    public static final String LASTNAME_TEXTBOX = "xpath=//input[@name='lastName']" ;
    public static final String EMPLOYEE_ID_TEXTBOX = "xpath=//label[text()='Employee Id']//parent::div//following-sibling::div/input" ;
    public static final String CREATE_LOGIN_DETAIL_CHECKBOX = "xpath=//span[@class='oxd-switch-input oxd-switch-input--active --label-right']" ;
    public static final String USERNAME_TEXTBOX = "xpath=//label[text()='Username']//parent::div//following-sibling::div/input" ;
    public static final String PASSWORD_TEXTBOX = "xpath=//label[text()='Password']//parent::div//following-sibling::div/input" ;
    public static final String CONFIRM_PASSWORD_TEXTBOX = "xpath=//label[text()='Confirm Password']//parent::div//following-sibling::div/input" ;
    public static final String SAVE_BUTTON = "xpath=//button[contains(string(),'Save')]" ;
    public static final String SUCCESSFULLY = "xpath=//p[text()='Successfully Saved']" ;

}
