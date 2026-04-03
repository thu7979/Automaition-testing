package pageOjects.orangehrm.myInfor;

import core.BasePage;
import org.openqa.selenium.WebDriver;
import pageOjects.PageGeneration;
import pagesUIs.orangehrm.myInfor.MyInforPageUI;

public class MyInforPO  extends BasePage {
    private WebDriver driver;
    public MyInforPO (WebDriver driver) {
        this.driver = driver;
    }

    public ContactDetailsPO openContactDetailsPage(WebDriver driver) {
        waitElementclickable(driver, MyInforPageUI.CONTACT_DETAIL_LINK);
        clickToElement(driver, MyInforPageUI.CONTACT_DETAIL_LINK) ;
        return PageGeneration.getPage(ContactDetailsPO.class,driver);
    }

    public JobPO openJobPage (WebDriver driver) {
        waitElementclickable(driver, MyInforPageUI.JOB_LINK);
        clickToElement(driver, MyInforPageUI.JOB_LINK) ;
        return PageGeneration.getPage(JobPO.class,driver);
    }

    public DependentPO openDependentPage (WebDriver driver) {
        waitElementclickable(driver, MyInforPageUI.DENPENDENT_DETAILS);
        clickToElement(driver, MyInforPageUI.DENPENDENT_DETAILS) ;
        return PageGeneration.getPage(DependentPO.class,driver);
    }

    public PersonalDetailPO openPersonalPage (WebDriver driver) {
        waitElementclickable(driver, MyInforPageUI.PERSONAL_DETAILS);
        clickToElement(driver, MyInforPageUI.PERSONAL_DETAILS) ;
        return PageGeneration.getPage(PersonalDetailPO.class,driver);
    }
}
