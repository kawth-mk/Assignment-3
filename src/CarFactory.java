public class CarFactory {
    public static Volvo240 createVolvo240(double x, double y) {
        Volvo240 volvo = new Volvo240();
        volvo.setPosition(x, y);
        return volvo;
    }

    public static Saab95 createSaab95(double x, double y) {
        Saab95 saab = new Saab95();
        saab.setPosition(x, y);
        return saab;
    }
}