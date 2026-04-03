package standardoil;

public class David_rockerfeller extends JoinRockerfeller{
     // kế thừa kh cần khởi tạo
     static void main(String[] args) {
         David_rockerfeller david = new David_rockerfeller() ;
         david.companyname();
         david.viewpolicy();
         david.viewFiendship();

     }
     public void companyname () {
         viewcompanyname();
         viewFiendship();
     }
}
