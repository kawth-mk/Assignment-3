import javax.swing.Timer;

public class CarApplication {
    public static void main(String[] args) {
        CarSimulator simulator = new CarSimulator(CarView.WIDTH, CarView.HEIGHT - 80);
        simulator.addCar(CarFactory.createVolvo240(40, 40));
        simulator.addCar(CarFactory.createSaab95(40, 140));


        CarController controller = new CarController(simulator);
        CarView view = new CarView(controller);
        simulator.addObserver(view);


        Timer timer = new Timer(50, e -> {
            simulator.update();
        });
        timer.start();
    }
}