package pageOjects.orangehrm.myInfor;

import org.openqa.selenium.WebDriver;

public class JobPO extends MyInforPO {
    private WebDriver driver;
    public JobPO (WebDriver driver) {
        super(driver);
        this.driver = driver;
    }


}
