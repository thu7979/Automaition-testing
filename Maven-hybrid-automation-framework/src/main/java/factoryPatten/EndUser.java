package factoryPatten;

public class EndUser {
    static void main(String[] args) {
        CarFactory carFactory ;


        // muốn xem xe honda
        carFactory =  getCar("Honda") ;
        carFactory.viewcar();
        carFactory.drivecar();
        carFactory.buycar();

        // muốn xem xe Huyndai
        carFactory =  getCar("Huyndai") ;
        carFactory.viewcar();
        carFactory.drivecar();
        carFactory.buycar();

        // muốn xem xe Vinfast
        carFactory =  getCar("Vinfast") ;
        carFactory.viewcar();
        carFactory.drivecar();
        carFactory.buycar();


    }
    public static CarFactory getCar (String carName) {
        CarFactory carFactory = null;
        switch (carName) {
            case "Honda" :
                carFactory = new Honda();
                break;
            case "Huyndai" :
                carFactory = new Huyndai();
                break;
            case "Toyota" :
                carFactory = new Toyota();
                break;
            case "Vinfast" :
                carFactory = new Vinfast();
                break;
        }
        return carFactory;
    }

}
