package pageOjects;

import org.openqa.selenium.WebDriver;
import pageOjects.orangehrm.*;
import pageOjects.orangehrm.myInfor.PersonalDetailPO;

public class pageGenerator {
   public  static LoginPageOject getLoginPage (WebDriver driver) {
       return new LoginPageOject(driver) ;
   }

    public  static DashboardPageOject getDashboardPage (WebDriver driver) {
        return new DashboardPageOject(driver) ;
    }

    public  static EmployeeListPO getEmployeeList (WebDriver driver) {
        return new EmployeeListPO(driver) ;
    }

    public  static AddEmployeePageOject_Screen getAddEmployee (WebDriver driver) {
        return new AddEmployeePageOject_Screen(driver) ;
    }

    public  static PersonalDetailPO getPersonalDetail (WebDriver driver) {
        return new PersonalDetailPO(driver) ;
    }
}
