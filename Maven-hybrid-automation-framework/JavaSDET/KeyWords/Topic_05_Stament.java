package KeyWords;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;

import javax.lang.model.element.Element;
import java.util.List;

public class Topic_05_Stament {
    WebDriver driver ;
    static void main() throws InterruptedException {
        WebDriver driver ;
        String broserName = "Chrome" ;
        Thread.sleep(6000);

        // điều kieenj : if if-else switch-case : if-else là dùng cho 2 điều kiện trở lên

        //if
        if (broserName.equals("Chrome")) {
            driver = new FirefoxDriver() ;
        }

        //if-else
        if (broserName.equals("Chrome")) {
            driver = new ChromeDriver() ;

            //chỗ if else này là if còn thằng else chỉ ghi thôi , kh thể ghi 2 if liên tục được
        } else if (broserName.equals("Firefox")){
            driver = new FirefoxDriver();
        } else {
            driver = new EdgeDriver() ;
        }

        //switch-case
        switch (broserName) {
            case "chrome" :
                driver = new ChromeDriver();
                break;
            case "firefox" :
                driver = new FirefoxDriver();
                break;
            case "Edge" :
                driver = new EdgeDriver();
                break;

            // nếu kh rơi vào những case trên thì rơi vào case default
            default:
                throw new RuntimeException("not support ");
        }
        // vòng lặp : for do-while while
        //for classic
        int i = 10;

        for (int j = 0; j < i; j++) {
            System.out.println(j);
        }

        List<WebElement> elements = driver.findElements(By.cssSelector(""));

        //for-each
        for (WebElement element : elements) {
            element.getText();

        }

        //for classic
        for (int x = 0; x < elements.size(); x++) {
            if (elements.get(4).getText().equals("dev")) {
                elements.get(x).click();
            }
        }

        // while
        int t = 0;
        while ( t < 10 );
        System.out.println(t);
        t++ ;


        //do-while
        int z = 0 ;
        do {
            System.out.println(z);
        } while (z<i);

    }
    public boolean  isElementDisplay () {
        //try-catch
        try {
           return driver.findElement(By.cssSelector("")).isDisplayed();
        } catch (Exception e) {

            //throw ra 1 cái lỗi
            throw  new RuntimeException(e);
        } finally {

        }

    }
}
