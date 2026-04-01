import java.awt.*;
import java.awt.geom.Ellipse2D;
import javax.swing.*;

public class pngex extends JPanel {

    private Image image;

    public pngex() {
        // Load your image (make sure the file exists in the same directory or give full path)
        image = new ImageIcon("C:\\Users\\Marites Francisco\\Desktop\\GAME CREATION\\level 1\\tile 2 l1.png").getImage();
        setPreferredSize(new Dimension(300, 300));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2d = (Graphics2D) g.create(); // Create a copy for safe clipping

        // Create a shape (e.g., ellipse)
        Shape ellipse = new Ellipse2D.Double(50, 50, 200, 200);

        // Set the clipping region to the shape
        g2d.setClip(ellipse);

        // Draw the image inside the shape bounds
        g2d.drawImage(image, 50, 50, 200, 200, this);

        // Optional: Draw the shape outline (not clipped)
        g2d.setClip(null); // Remove clipping to draw border
        g2d.setColor(Color.BLACK);
        g2d.draw(ellipse);

        g2d.dispose(); // Clean up graphics context
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("PNG Inside Shape Example");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new pngex());
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
