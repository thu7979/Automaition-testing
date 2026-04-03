package core;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.Color;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import pageOjects.PageGeneration;
import pageOjects.techpanda.Admin.AdminLoginPO;
import pageOjects.techpanda.Admin.AdminOrderPO;
import pageOjects.techpanda.User.UserHome_PagePO;
import pagesUIs.PageBaseUI;

import java.time.Duration;
import java.util.List;
import java.util.Set;

public class BasePage {
    //global variable
    WebDriver driver ;
    // click vao 1 element

    //che dấu việc khơời tạo
    public static BasePage getBasePage () {
         return new BasePage();
    }

    //1- Phạm vi truy cập : Public
    //1.1- Privte : khi hàm này chỉ suwr dung trong chính cái basepage thôi
    //1.2- Protected : khi hàm này chi sử dụng cho các lớp kết thừa basepage
    //2- Kiểu dữ liệu của hàm :String
    //3- Tên hàm : gettitle
    //4- Tham số : nawmf trong ()
    //5- Kiểu dữ liệu trả về : là nó s return cái gì
//    protected String getTitle() {

    /// /        Response response = this.execute("getTitle");
    /// /        Object value = response.getValue();
    /// /        getwebelement();
    /// /
    /// /        // biểu thức tam nguyên
    /// /        // A == B : C
    /// /        return value == null ? "" : value.toString();
    ///
    ///
//
//    }

    public void OpenPageURL (WebDriver driver , String URL) {
        driver.get(URL);
    }

    // phải return nếu kh phải void
    public String getPageTile (WebDriver driver) {
        return driver.getTitle();

    }

    public String getPageURL (WebDriver driver)  {
        return driver.getCurrentUrl();
    }

    public void openPageURL (WebDriver driver, String URL) {
        driver.get(URL);
    }

    public String getPageSource (WebDriver driver) {
        return driver.getPageSource();
    }

    public void backtoPage (WebDriver driver ) {
        driver.navigate().back();
    }

    public void forwardToPage (WebDriver driver ) {
        driver.navigate().forward();
    }

    public void refereshCurrentPage (WebDriver driver ) {
        driver.navigate().refresh();
    }

    public void accecptToAlert (WebDriver driver) {
        waitAlertPrecent(driver).accept();
    }

    public void cancelToAlert (WebDriver driver) {
        waitAlertPrecent(driver).dismiss();

    }

    public String getAleartText (WebDriver driver) {
        return waitAlertPrecent(driver).getText();

    }

    public void senkeyToAleart (WebDriver driver , String KeyToSent) {
        waitAlertPrecent(driver).sendKeys(KeyToSent);

    }

    public void senkeyToElement (WebDriver driver , String locator , String Value) {
        getElement(driver,locator).sendKeys(Value);
    }

    private Alert waitAlertPrecent (WebDriver driver) {
        return new WebDriverWait(driver , Sorttimeout).until(ExpectedConditions.alertIsPresent());
    }
    public String getCurrentWindownID (WebDriver driver) {
        return driver.getWindowHandle() ;
    }

    public void switchToWindowbyURL (WebDriver driver , String URL ) {
        driver.switchTo().newWindow(WindowType.TAB).get(URL);
    }

    public void switchToWindowbyWindown (WebDriver driver , String URL ) {
        driver.switchTo().newWindow(WindowType.WINDOW).get(URL);
    }


    public void Switch_Title_window (WebDriver driver , String Title) throws InterruptedException {
        Set<String> all_windown = driver.getWindowHandles();
        for (String ID : all_windown) {
            driver.switchTo().window(ID);
            Thread.sleep(5000);
            if (driver.getTitle().contains(Title));
            break;
        }
    }

        public void Switch_Window_ID(WebDriver driver, String WindownID)  {
            Set<String> all_windown = driver.getWindowHandles();
            for (String ID : all_windown) {
                if (!ID.equals(WindownID)) {
                    driver.switchTo().window(ID);
                   break;
                }
            }
        }

    public void Close_windown_without_firstpage (WebDriver driver ,String WindownID) throws InterruptedException {
        Set<String> all_windown = driver.getWindowHandles();
        for (String ID : all_windown) {
            if (!ID.equals(WindownID)) {
                driver.switchTo().window(WindownID);
                Thread.sleep(5000);
                driver.close();
            }
        }
        driver.switchTo().window(WindownID);
    }
    public void sleepInSecond(int timeout) {
        try {
            Thread.sleep(timeout * 1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    private By getByLocator(String locatorType) {
        if (locatorType == null || locatorType.trim().isEmpty()) {
            throw new IllegalArgumentException("Locator type cannot be null or empty.");
        }

        String[] locatorArr = locatorType.split("=", 2);
        String locatorValue = locatorArr[1].trim();

        switch (locatorArr[0].trim().toUpperCase()) {
            case "ID":
                return By.id(locatorValue);
            case "CLASS":
                return By.className(locatorValue);
            case "NAME":
                return By.name(locatorValue);
            case "TAG":
                return By.tagName(locatorValue);
            case "LINK":
                return By.linkText(locatorValue);
            case "PARTIAL":
                return By.partialLinkText(locatorValue);
            case "CSS":
                return By.cssSelector(locatorValue);
            case "XPATH":
                return By.xpath(locatorValue);
            default:
                throw new IllegalArgumentException("Locator type is not supported: " + locatorType);
        }
    }
    private WebElement getwebelement() {
        return driver.findElement(By.cssSelector(""));
    }

    // xem thử kiểu dữ liệu trả về ở cuoosi  là kiểu dữ liệu gì rooif sửa chỗ public , khác void thì phải return hết
    public String getElementText(WebDriver driver , String locator) {
        return getwebelement().getText();
    }

    public void SenkeyElement() {
        String locator;
    }

    public void SelectElement() {
        String locator;
        for (int i = 0; i < 10; i++) {
            if (i == 5) {
                String name = "";
            }
        }
        String browsername;
    }



    private static By getXpath(String Locator) {
        return By.xpath(Locator);
    }

    // hàm này chỉ dùng trong cái class này nên để private
    private WebElement getElement(WebDriver driver, String Locator) {
        return driver.findElement(getByLocator(Locator));
    }


    // NGoai void ra thi phải return hết
    private List<WebElement> getListElement (WebDriver driver, String Locator) {
       return driver.findElements(getByLocator(Locator));
    }


    public void clickToElement (WebDriver driver, String Locator) {
        getElement(driver, Locator).click();
    }

    public void SenkeyToElement(WebDriver driver, String Locator, String valueTosend) {
        getElement(driver, Locator).sendKeys(valueTosend);
    }


    //chọn item trong dropdonw
    public void SelectItemInDropDonw (WebDriver driver, String Locator, String TextItem) {
       new Select(getElement(driver,Locator)).selectByVisibleText(TextItem);

    }
    // chọn item đầu tiên
    public String GetSelectedItemInDropDown (WebDriver driver , String Locator) {
       return new Select(getElement(driver ,Locator )) .getFirstSelectedOption().getText() ;
    }

    // chọn nhiều item trong dropdown
    public boolean isDropDownMultiple (WebDriver driver , String Locator) {
        return new Select(getElement(driver,Locator )).isMultiple() ;
    }


    public void Select_item_EDITabledropdown(WebDriver driver ,String editableXPATH, String ChildXPATH , String ExpectedTextItem) throws InterruptedException {
        // dropdown Job Title
        //* 1 - lúc đầu ko cần click
        getElement(driver,editableXPATH).clear();
        getElement(driver ,editableXPATH ).sendKeys(ExpectedTextItem);
        Thread.sleep(2000);
        //* 2 - chờ cho các item trong dropdown load hết ra (parent locator)
        List<WebElement> all_item = new WebDriverWait(driver, Longtimeout).until(ExpectedConditions.
                presenceOfAllElementsLocatedBy(By.xpath(ChildXPATH)));
        //* 3 - kiểm tra tât cả các item xem đâu là item câần chọn (child locator)
        for (WebElement temp : all_item) {
            String textitem = temp.getText();
            if (textitem.equals(ExpectedTextItem)) {
                temp.click();
                Thread.sleep(2000);
                break;
            }
        }
    }

    public void Select_item_Customdropdown(WebDriver driver, String XParentXPATH, String ChildXPATH , String ExpectedTextItem) throws InterruptedException {
        // dropdown Job Title
        //* 1 - click vào element để dropdown sổ ra
        getElement(driver,XParentXPATH ).click(); // PARENT XPATH ĐC TẠO XONG BỎ VÀO ĐÂY : RỒI BỎ LOCATOR Ở TRÊN
        //* 2 - chờ cho các item trong dropdown load hết ra (parent locator)
        List<WebElement> all_item = new WebDriverWait(driver, Longtimeout).until(ExpectedConditions.
                presenceOfAllElementsLocatedBy(By.xpath(ChildXPATH)));
        //* 3 - kiểm tra tât cả các item xem đâu là item câần chọn (child locator)
        for (WebElement temp : all_item) {
            String textitem = temp.getText();
            if (textitem.equals(ExpectedTextItem)) {
                temp.click();
                Thread.sleep(2000);
                break;
            }
        }
    }


    // NGoai void ra thi phải return hết
    public String GetElementText(WebDriver driver, String Locator) {
        return getElement(driver, Locator).getText();
    }

    public String GetElementDomAttribute(WebDriver driver, String Locator ,String attributename) {
        return getElement(driver, Locator).getDomAttribute(attributename);
    }

    public String GetElementDomProperty (WebDriver driver, String Locator ,String propertyname) {
        return getElement(driver, Locator).getDomProperty(propertyname);
    }
// lấy ra cái màu nền
    public String getElementCSS (WebDriver driver, String Locator ,String propertyname) {
        return getElement(driver, Locator).getCssValue(propertyname);
    }

    public String getHexaColor (WebDriver driver, String Locator ,String RGBAValue) {
        return Color.fromString(RGBAValue).asHex().toUpperCase();
    }

    public int getListElementsize (WebDriver driver, String Locator) {
        return getListElement (driver , Locator).size();
    }

    public boolean isElementDisplay (WebDriver driver , String Locator) {
       return getElement(driver,Locator).isDisplayed();
    }

    public boolean isElementEnable (WebDriver driver , String Locator) {
        return getElement(driver,Locator).isEnabled();
    }

    public boolean isElementSelected (WebDriver driver , String Locator) {
        return getElement(driver,Locator).isSelected();
    }

    public void CheckToCheckBoxRadio (WebDriver driver , String Locator) {
        if (!isElementSelected(driver,Locator)) {
            clickToElement(driver,Locator );
        }
    }
// chọn rồi , click cái nữa là nó bỏ chọn
    public void unCheckToCheckBox (WebDriver driver , String Locator) {
        if (isElementSelected(driver,Locator)) {
            clickToElement(driver,Locator );
        }
    }

    public WebDriver switchToFrame (WebDriver driver , String Locator) {
       return driver.switchTo().frame(getElement(driver,Locator)) ;
    }
//switch 3 thằng trở lên
    public WebDriver switchToDefaultContent (WebDriver driver , String Locator) {
        return driver.switchTo().defaultContent() ;
    }
//action phải có perform
    public void leftclicktoElement (WebDriver driver , String Locator) {
      new Actions(driver).click(getElement(driver,Locator )).perform();
    }

    public void righttclicktoElement (WebDriver driver , String Locator) {
        new Actions(driver).contextClick(getElement(driver,Locator )).perform();
    }

    public void doubleclicktoElement (WebDriver driver , String Locator) {
        new Actions(driver).doubleClick(getElement(driver,Locator )).perform();
    }

    public void HoverToElement (WebDriver driver , String Locator) {
        new Actions(driver).moveToElement(getElement(driver,Locator )).perform();
    }

    public void dragAnddrop (WebDriver driver , String sourceLocator , String targetLocator) {
        new Actions(driver).dragAndDrop(getElement(driver,sourceLocator),getElement(driver, targetLocator)).perform();
    }

    public void srollToElement(WebDriver driver , String Locator ) {
        new Actions(driver).scrollToElement(getElement(driver,Locator )).perform();
    }


    public void highlightElement(WebDriver driver,String locator) {
        JavascriptExecutor Jsexcutor = (JavascriptExecutor) driver;
        WebElement element = getElement(driver ,locator);

        String originalStyle = element.getAttribute("style");
        Jsexcutor.executeScript("arguments[0].setAttribute('style', arguments[1])", element, "border: 2px solid red; border-style: dashed;");
        sleepInSecond(2);
        Jsexcutor.executeScript("arguments[0].setAttribute('style', arguments[1])", element, originalStyle);
    }
    public void clickToElementByJS(WebDriver driver,String locator) {
        JavascriptExecutor Jsexcutor = (JavascriptExecutor) driver;

        Jsexcutor.executeScript("arguments[0].click();", getElement(driver,locator));
        sleepInSecond(3);
    }

    public void scrollToElementOnTop(WebDriver driver,String locator) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", getElement(driver,locator));

    }

    public void scrollToElementOnDown(WebDriver driver,String locator) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(false);", getElement(driver,locator));

    }

    public String getElementValidationMessage(WebDriver driver,String locator) {
        return (String) ((JavascriptExecutor) driver).executeScript("return arguments[0].validationMessage;", getElement(driver,locator));

    }

    public WebElement waitElemntVisible (WebDriver driver, String locator) {
       return new WebDriverWait(driver,Longtimeout).until(ExpectedConditions.visibilityOfElementLocated(getByLocator(locator)));
    }

    public List<WebElement> waitListElemntVisible (WebDriver driver, String locator) {
        return new WebDriverWait(driver,Longtimeout).until(ExpectedConditions.visibilityOfAllElementsLocatedBy(getByLocator(locator)));
    }

    public boolean waitElementInvisible (WebDriver driver, String locator) {
        return new WebDriverWait(driver,Longtimeout).until(ExpectedConditions.invisibilityOfElementLocated(getByLocator(locator)));
    }

    public boolean waitListElementInvisible (WebDriver driver, String locator) {
        return new WebDriverWait(driver,Longtimeout).until(ExpectedConditions.invisibilityOfAllElements(getListElement(driver,locator)));
    }

    public WebElement waitElementPrecent (WebDriver driver, String locator) {
        return new WebDriverWait(driver,Longtimeout).until(ExpectedConditions.presenceOfElementLocated(getByLocator(locator)));
    }

    public List<WebElement> waitListElementPrecent (WebDriver driver, String locator) {
        return new WebDriverWait(driver,Longtimeout).until(ExpectedConditions.presenceOfAllElementsLocatedBy(getByLocator(locator)));
    }

    public boolean waitElementSelected (WebDriver driver, String locator) {
        return new WebDriverWait(driver,Longtimeout).until(ExpectedConditions.elementToBeSelected(getByLocator(locator)));
    }

    public WebElement waitElementclickable (WebDriver driver, String locator) {
        Duration timeout = Longtimeout;
        return new WebDriverWait(driver, timeout).until(ExpectedConditions.elementToBeClickable(getByLocator(locator)));
    }

    public AdminLoginPO openAdminPage (WebDriver driver, String adminURL) {
        openPageURL(driver,adminURL);
        return PageGeneration.getPage(AdminLoginPO.class , driver) ;
    }

    public UserHome_PagePO openUserPage(WebDriver driver, String userURL) {
        openPageURL(driver, userURL);
        return PageGeneration.getPage(UserHome_PagePO.class, driver);
    }

    public boolean isLoadingIconDisappear (WebDriver driver  ) {
        return waitElementInvisible (driver, "//div[@class='oxd-loading-spinner']") ;
    }

    public AdminOrderPO openOderPage (WebDriver driver) {
        waitElementclickable(driver, PageBaseUI.ADMIN_SALES_HEADER);
        HoverToElement(driver , PageBaseUI.ADMIN_SALES_HEADER);

        waitElementclickable(driver, PageBaseUI.ADMIN_ODER_PAGE);
        clickToElement(driver , PageBaseUI.ADMIN_ODER_PAGE);
        return PageGeneration.getPage(AdminOrderPO.class , driver);
    }

    public UserHome_PagePO LogOutAccount (WebDriver driver) {
        waitElementclickable(driver, PageBaseUI.USER_ACCOUNT_HEADER);
        clickToElement(driver , PageBaseUI.USER_ACCOUNT_HEADER);

        waitElementclickable(driver, PageBaseUI.USER_LOGOUT_ACCOUNT);
        clickToElement(driver , PageBaseUI.USER_LOGOUT_ACCOUNT);
        sleepInSecond(6);
        return PageGeneration.getPage(UserHome_PagePO.class, driver);
    }

    public AdminLoginPO LogoutAdminAccount(WebDriver driver) {
        waitElementclickable(driver, PageBaseUI.LOGOUT_ADMIN_ACCOUNT);
        clickToElement(driver, PageBaseUI.LOGOUT_ADMIN_ACCOUNT);
        return PageGeneration.getPage(AdminLoginPO.class , driver);
    }

    private
    Duration Longtimeout = Duration.ofSeconds(30);
    Duration Sorttimeout = Duration.ofSeconds(10);


}
