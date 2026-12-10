import java.util.List;

public interface SimulationObserver {
    void onSimulationUpdated(List<Car> cars);
}