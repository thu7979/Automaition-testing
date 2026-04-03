package standardoil;

public class JoinRockerfeller {

    // cho tất cả mọi người đều biết
    // thộc tính
    public String companyname = "standardOil" ;
    public String companyProduct = "E95 oil" ;

    // chỉ trong cty / default...
    String viewCompanypolicy = "Salary and fax" ;

    // chir kế thừa mới xem được thôi , trong cty không xem đuoợc
    protected String rockerfriendship = "abraham lincoln president";

    // chỉ 1 mình xem
    private String KeyCompany = "ROCK-2025";

    // phương thức
    public void viewcompanyname () {
        System.out.println(companyname);
    }

    void viewpolicy () {
        System.out.println(viewCompanypolicy);
    }

    protected void viewFiendship () {
        System.out.println(rockerfriendship);
    }

    private void viewkey () {
        System.out.println(KeyCompany);
    }


    static void main(String[] args) {
        JoinRockerfeller join = new JoinRockerfeller();
        join.viewcompanyname();
        join.viewFiendship();
        join.viewkey();
    }
}
