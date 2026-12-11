public interface CarControl {
    void gas(int amount);
    void brake(int amount);
    void turnLeft();
    void turnRight();
    void startCars();
    void stopCars();
    void turboOn();
    void turboOff();
    void addCar();
    void removeCar();
}