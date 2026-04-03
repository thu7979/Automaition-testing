package core;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.Color;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.Set;

public class BasePageFactory {
    //global variable
    WebDriver driver ;
    // click vao 1 element

    //che dấu việc khơời tạo
    public static BasePageFactory getBasePage () {
         return new BasePageFactory();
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

    public void senkeyToElement (WebDriver driver , WebElement element , String Value) {
        element.sendKeys(Value);
    }

    private Alert waitAlertPrecent (WebDriver driver) {
        return new WebDriverWait(driver , Sorttimeout).until(ExpectedConditions.alertIsPresent());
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
    private WebElement getwebelement() {
        return driver.findElement(By.cssSelector(""));
    }

    // xem thử kiểu dữ liệu trả về ở cuoosi  là kiểu dữ liệu gì rooif sửa chỗ public , khác void thì phải return hết
    public String getElementText(WebDriver driver , String locator) {
        return getwebelement().getText();
    }





    private static By getXpath(String Locator) {
        return By.xpath(Locator);
    }

    // hàm này chỉ dùng trong cái class này nên để private
    private WebElement getElement(WebDriver driver, String Locator) {
        return driver.findElement(getXpath(Locator));
    }


    // NGoai void ra thi phải return hết
    private List<WebElement> getListElement (WebDriver driver, String Locator) {
       return driver.findElements(getXpath(Locator));
    }


    public void clickToElement (WebDriver driver, WebElement element) {
        element.click();
    }

    public boolean isElementDisplay (WebDriver driver , WebElement element) {
        return element.isDisplayed();
    }

    public void SenkeyToElement(WebDriver driver, WebElement element, String valueTosend) {
        element.sendKeys(valueTosend);
    }


    // NGoai void ra thi phải return hết
    public String GetElementText(WebDriver driver, WebElement element) {
        return element.getText();
    }

    public String GetElementDomAttribute(WebDriver driver,  WebElement element ,String attributename) {
        return element.getDomAttribute(attributename);
    }

    public String GetElementDomProperty (WebDriver driver,  WebElement element ,String propertyname) {
        return element.getDomProperty(propertyname);
    }

    public WebElement waitElemntVisible (WebDriver driver,  WebElement element) {
       return new WebDriverWait(driver,Longtimeout).until(ExpectedConditions.visibilityOf((element)));
    }

    public List<WebElement> waitListElemntVisible (WebDriver driver,  List<WebElement> elements) {
        return new WebDriverWait(driver,Longtimeout).until(ExpectedConditions.visibilityOfAllElements(elements));
    }

    public boolean waitElementInvisible (WebDriver driver, WebElement element) {
        return new WebDriverWait(driver,Longtimeout).until(ExpectedConditions.invisibilityOf(element));
    }

    public boolean waitListElementInvisible (WebDriver driver, List<WebElement> elements) {
        return new WebDriverWait(driver,Longtimeout).until(ExpectedConditions.invisibilityOfAllElements(elements));
    }


    public WebElement waitElementclickable (WebDriver driver, WebElement element ) {
        Duration timeout = Longtimeout;
        return new WebDriverWait(driver, timeout).until(ExpectedConditions.elementToBeClickable(element));
    }

    public boolean isLoadingIconDisappear (WebDriver driver  ) {
        return waitElementInvisible (driver, driver.findElement(By.xpath("//div[@class='oxd-loading-spinner']"))) ;

    }
    private
    Duration Longtimeout = Duration.ofSeconds(30);
    Duration Sorttimeout = Duration.ofSeconds(10);

}
