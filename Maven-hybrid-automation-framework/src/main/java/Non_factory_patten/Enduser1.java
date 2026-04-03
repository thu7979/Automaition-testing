package Non_factory_patten;

public class Enduser1 {
    static void main(String[] args) {
        // đến địa điểm xe honda
        Honda honda = new Honda();
        honda.viewCar();
        honda.driveCar();
        honda.buyCar();

        // đến địa điểm xe huyndai
        Huyndai huyndai = new Huyndai();
        huyndai.viewCar();
        huyndai.viewCar();
        huyndai.buyCar();

        // đến địa điểm xe vinfast
        Vinfast vinfast = new Vinfast();
        vinfast.viewCar();
        vinfast.viewCar();
        vinfast.buyCar();

    }
}
