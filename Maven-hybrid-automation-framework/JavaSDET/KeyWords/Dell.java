package KeyWords;

public class Dell extends  Networking implements Computer {
    // class kees thừa class dùng extends
    // class ke thừa interface thì dùng implement

    String ssd = "samsung990" ; // global

    public Dell (String ssd) { // biến local
        //trong hàm khoiwr tạo của class con phải gọi qa hàm tạo của class cha bằng từ khóa super
        super("Router");

        System.out.println(ssd);
        System.out.println(this.ssd); // lấy biếb global
    }

}
