package javaOject;

public abstract class Car  {

    //đây là hàm abstract method vì  có dấu ; ở cuối
    // bắt buộc phải override (ghi đè)
    public abstract void viewcar () ;


    // đây là hàm Non-abstract method
    // còn đây là hàm bình thường , có dấu {} là có phần thân
    // cho các lớp con (sub-class) sử dụng trực tiếp
    // cũng cho phép override lại
    public void drivecar () {

    }

}
