public class CarController implements CarControl {
    private CarSimulator simulator;

    public CarController(CarSimulator simulator) {
        this.simulator = simulator;
    }

    public void gas(int amount) {
        simulator.gas(amount);
    }

    public void brake(int amount) {
        simulator.brake(amount);
    }

    public void turnLeft() {
        simulator.turnLeft();
    }

    public void turnRight() {
        simulator.turnRight();
    }

    public void startCars() {
        simulator.startCars();
    }

    public void stopCars() {
        simulator.stopCars();
    }

    public void turboOn() {
        simulator.turboOn();
    }

    public void turboOff() {
        simulator.turboOff();
    }

    public void addCar() {
        int count = simulator.getCars().size();
        int row = count / 4;
        double x = 40 + (count % 4) * 180;
        double y = 40 + row * 100;

        Car car;
        if (Math.random() < 0.5) {
            car = CarFactory.createVolvo240(x, y);
        } else {
            car = CarFactory.createSaab95(x, y);
        }

        simulator.addCar(car);
    }

    public void removeCar() {
        simulator.removeCar();
    }

}
