import javax.swing.Timer;

public class CarApplication {
    public static void main(String[] args) {
        CarSimulator simulator = new CarSimulator(CarView.WIDTH, CarView.HEIGHT - 80);
        Volvo240 volvo = new Volvo240();
        volvo.setPosition(40, 40);
        Saab95 saab = new Saab95();
        saab.setPosition(40, 140);
        simulator.addCar(volvo);
        simulator.addCar(saab);

        CarController controller = new CarController(simulator);
        CarView view = new CarView(controller);

        Timer timer = new Timer(50, e -> {
            simulator.update();
            view.showCars(simulator.getCars());
        });
        timer.start();
    }
}