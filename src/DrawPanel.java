import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.imageio.ImageIO;
import javax.swing.JPanel;

public class DrawPanel extends JPanel {
    private List<Car> cars = new ArrayList<>();
    private BufferedImage volvoImage;
    private BufferedImage saabImage;

    public DrawPanel(int width, int height) {
        setPreferredSize(new Dimension(width, height));
        setBackground(Color.GREEN);
        try {
            volvoImage = ImageIO.read(getClass().getResource("/pics/Volvo240.jpg"));
            saabImage = ImageIO.read(getClass().getResource("/pics/Saab95.jpg"));
        } catch (IOException e) {
            System.out.println("Could not load the car images.");
        }
    }
    public void setCars(List<Car> cars) {
        this.cars = cars;
        repaint();
    }
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        for (Car car : cars) {
            int x = (int) car.getX();
            int y = (int) car.getY();
            if (car.getModelName().equals("Volvo240")) {
                g.drawImage(volvoImage, x, y, 100, 60, null);
            } else if (car.getModelName().equals("Saab95")) {
                g.drawImage(saabImage, x, y, 100, 60, null);
            }
        }
    }
}