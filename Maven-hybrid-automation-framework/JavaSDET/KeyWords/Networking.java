package KeyWords;

public class Networking {

    // phạm vị truy caapj  = access modifier
    // thể hiện tính chất đóng gói

    // sử dụng trong phạm vi class này
    private String switchProduct = "";

    // sử dụng thông qua thừa kế
    protected String hubProduct = "";

    // sử dụng trong cùng package
    String firewallProduct = "" ;

    //Dùng trong toàn bộ hệ thống framework
    public String routerProduct = "";

    // hàm khởi tạo
    public Networking (String Productname) {

    }
}
