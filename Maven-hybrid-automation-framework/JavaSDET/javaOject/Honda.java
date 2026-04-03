package javaOject;

public class Honda extends Car {
    String hondacivic;

    static void main(String[] args) {
        //dđy là đối tuowngj
        Honda honda = new Honda();
        honda.drivecar();

        Honda city = new Honda();
    }
    public void viewhondacivic () {

    }

    @Override
    public void viewcar() {
        drivecar();
    }


// Non-abtract class không chứa 1 abstract method (hàm)
    //abstract method (hàm) - hàm kh có phần thân
    // sử dung để cho các lớp con kees thuawf phải implement lại
    //public abstract void drivehondacivic () {



}
