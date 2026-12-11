import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.SpinnerNumberModel;

public class CarView extends JFrame implements SimulationObserver {
    public static final int WIDTH = 800;
    public static final int HEIGHT = 560;
    private DrawPanel drawPanel = new DrawPanel(WIDTH, HEIGHT - 80);

    public CarView(CarControl control) {
        setTitle("Car Simulator");
        setLayout(new BorderLayout());
        add(drawPanel, BorderLayout.CENTER);

        JSpinner amount = new JSpinner(new SpinnerNumberModel(50, 0, 100, 1));
        JPanel buttons = new JPanel(new GridLayout(4, 3));
        buttons.add(amount);

        JButton gas = new JButton("Gas");
        JButton brake = new JButton("Brake");
        JButton left = new JButton("Turn left");
        JButton right = new JButton("Turn right");
        JButton start = new JButton("Start");
        JButton stop = new JButton("Stop");
        JButton turboOn = new JButton("Turbo on");
        JButton turboOff = new JButton("Turbo off");
        JButton addCar = new JButton("Add car");
        JButton removeCar = new JButton("Remove car");

        buttons.add(gas); buttons.add(brake);
        buttons.add(left); buttons.add(right);
        buttons.add(start); buttons.add(stop);
        buttons.add(turboOn); buttons.add(turboOff);
        buttons.add(addCar); buttons.add(removeCar);

        gas.addActionListener(e -> control.gas((int) amount.getValue()));
        brake.addActionListener(e -> control.brake((int) amount.getValue()));
        left.addActionListener(e -> control.turnLeft());
        right.addActionListener(e -> control.turnRight());
        start.addActionListener(e -> control.startCars());
        stop.addActionListener(e -> control.stopCars());
        turboOn.addActionListener(e -> control.turboOn());
        turboOff.addActionListener(e -> control.turboOff());
        addCar.addActionListener(e -> control.addCar());
        removeCar.addActionListener(e -> control.removeCar());

        add(buttons, BorderLayout.SOUTH);
        pack();
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    @Override
    public void onSimulationUpdated(List<Car> cars) {
        drawPanel.setCars(cars);
        repaint();
    }

    public void showCars(List<Car> cars) {
        drawPanel.setCars(cars);
    }
}