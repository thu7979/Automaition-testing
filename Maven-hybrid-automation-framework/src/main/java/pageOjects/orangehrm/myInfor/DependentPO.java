package pageOjects.orangehrm.myInfor;

import core.BasePage;
import org.openqa.selenium.WebDriver;
import pageOjects.PageGeneration;

public class DependentPO extends MyInforPO {
    private WebDriver driver;

    public DependentPO(WebDriver driver) {
        super(driver);
        this.driver = driver;
    }
}
