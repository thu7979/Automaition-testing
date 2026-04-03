package core;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.Color;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.Set;

public class BasePage_VietHam {
   // Web browser
    //1- Phạm vi truy cập : Public
    //2- Kiểu dữ liệu của hàm :String
    //3- Tên hàm : gettitle
    //4- Tham số : nawmf trong ()
    //5- Kiểu dữ liệu trả về : là nó s return cái gì

    // void khong can return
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

    private Alert waitAlertPrecent (WebDriver driver) {
       return new WebDriverWait(driver , Duration.ofSeconds(10)).until(ExpectedConditions.alertIsPresent());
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

    private static By getXpath(String locator) {
        return By.xpath(locator);
    }

    private static WebElement getElement(WebDriver driver, String locator) {
        return driver.findElement(getXpath(locator));
    }
    private static List<WebElement> getElements(WebDriver driver, String locator) {
        return driver.findElements(By.xpath(locator));
    }

    public void  ClickElement (WebDriver driver, String locator ) {
        getElement(driver, locator).click();
    }


    public void senkeyToElement (WebDriver driver , String locator) {
        getElement(driver, locator).sendKeys();
    }

    public void selectItemInDropDown (WebDriver driver , String locator, String TextItem) {
        new Select(getElement(driver ,locator)).selectByVisibleText(TextItem);
    }

    public String GetSelectedItemInDropDown (WebDriver driver , String locator) {
        return new Select(getElement(driver ,locator )).getFirstSelectedOption().getText();
    }

    public boolean isDropDownMultiple (WebDriver driver , String locator ) {
       return new Select(getElement(driver , locator)).isMultiple();
    }

    public String GetElementText (WebDriver driver , String locator) {
      return  getElement(driver, locator).getText();
    }

    public String GetElementDomAttribute (WebDriver driver , String locator , String textAttribute) {
        return getElement(driver,locator).getDomAttribute(textAttribute) ;
    }

    public String GetElementDomProperty (WebDriver driver , String locator , String Propertyname) {
       return getElement(driver , locator).getDomProperty(Propertyname) ;
    }

    public String getElementCSS (WebDriver driver , String locator ,String Propertyname ) {
      return getElement(driver,locator).getCssValue(Propertyname);
    }

    public String getHexaColor (WebDriver driver , String locator , String RGBAValue) {
       return Color.fromString(RGBAValue).asHex().toUpperCase();
    }
    public void getListElementsize (WebDriver driver , String locator) {
        getElements(driver, locator).size();
    }

    public void isElementDisplay (WebDriver driver , String locator) {
        getElement(driver,locator).isDisplayed();
    }

    public boolean isElementEnable (WebDriver driver , String locator) {
        return getElement(driver, locator).isEnabled();
    }

    public boolean isElementSelected (WebDriver driver , String locator) {
        return getElement(driver,locator).isSelected();
    }

    public void CheckToCheckBoxRadio (WebDriver driver , String locator) {
        if (!isElementSelected(driver,locator)) {
            ClickElement(driver , locator);
        }
    }

    public void unCheckToCheckBox (WebDriver driver , String locator) {
        if (isElementSelected(driver,locator)) {
            ClickElement(driver,locator);
        }
    }

    public WebDriver switchToFrame (WebDriver driver , String locator) {
       return driver.switchTo().frame(getElement(driver , locator));
    }

    public WebDriver switchToDefaultContent(WebDriver driver , String locator) {
        return  driver.switchTo().defaultContent();
    }

    public void leftClicktoElement (WebDriver driver , String locator) {
        new Actions(driver).click(getElement(driver,locator)).perform();
    }
    
    
    public void righttClicktoElement (WebDriver driver , String locator) {
        new Actions(driver).contextClick().perform();
    }
    
    public void doubleClicktoElement (WebDriver driver , String locator ) {
        new Actions(driver).doubleClick().perform();
    }
    
    public void HoverToElement (WebDriver driver , String locator) {
        new Actions(driver).moveToElement(getElement(driver,locator)).perform();
    }
    
    public void dragAnddrop (WebDriver driver , String locator , String source , String target) {
        new Actions(driver).dragAndDrop(getElement(driver,locator),getElement(driver,source)).perform();
    }
    
    public void srollToElement (WebDriver driver , String locator , String source , String target) {
        new Actions(driver).scrollToElement((getElement(driver, locator))).perform();
    }
    
    public WebElement waitElemntVisible (WebDriver driver , String locator ) {
       return new WebDriverWait(driver, Longtimeout).until(ExpectedConditions.visibilityOfElementLocated(getXpath(locator)));
    }

    public List<WebElement> waitListElemntVisible (WebDriver driver , String locator) {
       return new WebDriverWait(driver, Longtimeout).until(ExpectedConditions.visibilityOfAllElementsLocatedBy(getXpath(locator)));
    }

    public boolean waitElementInvisible (WebDriver driver , String locator) {
       return new WebDriverWait(driver,Longtimeout).until(ExpectedConditions.invisibilityOfElementLocated(getXpath(locator)));
    }

    public WebElement waitElementPrecent (WebDriver driver , String locator) {
       return new WebDriverWait(driver,Longtimeout).until(ExpectedConditions.presenceOfElementLocated(getXpath(locator)));
    }

    public List<WebElement> waitListElementPrecent (WebDriver driver , String locator) {
        return new WebDriverWait(driver,Longtimeout).until(ExpectedConditions.presenceOfAllElementsLocatedBy(getXpath(locator)));
    }
    public boolean waitElementSelected (WebDriver driver , String locator) {
        return new WebDriverWait(driver,Longtimeout).until(ExpectedConditions.elementToBeSelected(getXpath(locator)));
    }

    public WebElement waitElementClickable (WebDriver driver , String locator) {
        return new WebDriverWait(driver,Longtimeout).until(ExpectedConditions.elementToBeClickable(getXpath(locator)));
    }


    private
    Duration Longtimeout = Duration.ofSeconds(30);
    Duration Shorttimeout = Duration.ofSeconds(10);

}

