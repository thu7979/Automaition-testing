package KeyWords;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Global_Variable {

    //Biến Non-static
    String addressname = "vietnam";

    // BIẾN TĨNH  : static
    static String FullName = "dangduythu" ;

    // biến final :
    static final String firstName = "dang";

    //biến static final :
    static final String browserName = "Chrome" ;

    static void main() {
        // new : muốn khởi tạo 1 class lên : tạo ra 1 đối tương / instance
        // 1 class có thể taoj ra N đối tượng
        Global_Variable globalVariable = new Global_Variable();

        System.out.println(globalVariable instanceof Global_Variable);



        //interface dùng qua cách implements chứ không new

        //Biến Non-static : dùng thông qua 1 cái instance/ đối tượng  đại diện cho class đó
        System.out.println(globalVariable.addressname);
        // đc phép
        globalVariable.addressname = "HCM";

        // BIẾN TĨNH  : static : trực tiếp từ class , không cần instance
        System.out.println(firstName);
        // kh đc phép vì nó là final
        //globalVariable.firstName = "DUYTHU ";

        //biến static final : thuộc phạm vi class và kh đc ghi đè



    }

    static void Clicktobutton () {

    }

    // gọi hàm tuần tự , không được phép truy cập cùng thời điểm
    public synchronized WebDriver getbrowserDriver () {
        WebDriver driver = new FirefoxDriver();
        return driver ;
    }
}
