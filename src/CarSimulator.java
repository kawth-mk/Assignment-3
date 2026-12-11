import java.util.ArrayList;
import java.util.List;

public class CarSimulator {
    private List<Car> cars = new ArrayList<>();
    private List<SimulationObserver> observers = new ArrayList<>();
    private int width;
    private int height;

    public CarSimulator(int width, int height) {
        this.width = width;
        this.height = height;
    }

    public void addObserver(SimulationObserver observer) {
        if (observer != null && !observers.contains(observer)) {
            observers.add(observer);
        }
    }

    public void removeObserver(SimulationObserver observer) {
        observers.remove(observer);
    }

    private void notifyObservers() {
        List<Car> snapshot = new ArrayList<>(cars);
        for (SimulationObserver observer : observers) {
            observer.onSimulationUpdated(snapshot);
        }
    }

    public void addCar(Car car) {
        if (cars.size() < 10 && car != null) {
            cars.add(car);
            notifyObservers();
        }
    }

    public void removeCar() {
        if (!cars.isEmpty()){
            cars.remove(cars.size() - 1);
            notifyObservers();
        }
    }

    public List<Car> getCars() {
        return new ArrayList<>(cars);
    }

    public void update() {
        for (Car car : cars) {
            car.move();

            double x = car.getX();
            double y = car.getY();
            boolean hitWall = false;

            if (x < 0) {
                x = 0;
                hitWall = true;
            } else if (x > width - 100) {
                x = width - 100;
                hitWall = true;
            }

            if (y < 0) {
                y = 0;
                hitWall = true;
            } else if (y > height - 60) {
                y = height - 60;
                hitWall = true;
            }

            if (hitWall) {
                car.setPosition(x, y);
                car.stopEngine();
                car.turnLeft();
                car.turnLeft();
                car.startEngine();
            }
        }
        notifyObservers();
    }

    public void gas(int amount) {
        for (Car car : cars) {
            car.gas(amount / 100.0);
        }
    }

    public void brake(int amount) {
        for (Car car : cars) {
            car.brake(amount / 100.0);
        }
    }

    public void turnLeft() {
        for (Car car : cars) {
            car.turnLeft();
        }
    }

    public void turnRight() {
        for (Car car : cars) {
            car.turnRight();
        }
    }

    public void startCars() {
        for (Car car : cars) {
            car.startEngine();
        }
    }

    public void stopCars() {
        for (Car car : cars) {
            car.stopEngine();
        }
    }

    public void turboOn() {
        for (Car car : cars) {
            if (car instanceof Saab95) {
                ((Saab95) car).setTurboOn();
            }
        }
    }

    public void turboOff() {
        for (Car car : cars) {
            if (car instanceof Saab95) {
                ((Saab95) car).setTurboOff();
            }
        }
    }
}