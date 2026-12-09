public class CarController implements CarControl {
    private CarSimulator simulator;

    public CarController(CarSimulator simulator) {
        this.simulator = simulator;
    }
    public void gas(int amount) { simulator.gas(amount); }
    public void brake(int amount) { simulator.brake(amount); }
    public void turnLeft() { simulator.turnLeft(); }
    public void turnRight() { simulator.turnRight(); }
    public void startCars() { simulator.startCars(); }
    public void stopCars() { simulator.stopCars(); }
    public void turboOn() { simulator.turboOn(); }
    public void turboOff() { simulator.turboOff(); }
}