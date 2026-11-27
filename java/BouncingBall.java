import javax.swing.*;
import java.awt.*;

/**
 * Standalone Java Swing animation example.
 * Compile: javac BouncingBall.java
 * Run:     java BouncingBall
 */
public class BouncingBall extends JPanel {
    private int x = 35;
    private int y = 45;
    private int dx = 3;
    private int dy = 2;
    private final int diameter = 36;

    public BouncingBall() {
        setPreferredSize(new Dimension(600, 360));
        setBackground(new Color(15, 23, 42));

        // Swing timer updates the position about 60 times per second.
        new Timer(16, event -> {
            x += dx;
            y += dy;

            if (x <= 0 || x + diameter >= getWidth()) dx = -dx;
            if (y <= 0 || y + diameter >= getHeight()) dy = -dy;

            repaint();
        }).start();
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);
        Graphics2D g = (Graphics2D) graphics.create();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                           RenderingHints.VALUE_ANTIALIAS_ON);

        GradientPaint gradient = new GradientPaint(
            x, y, new Color(57, 214, 196),
            x + diameter, y + diameter, new Color(139, 124, 255)
        );
        g.setPaint(gradient);
        g.fillOval(x, y, diameter, diameter);

        g.setColor(Color.WHITE);
        g.drawString("Java Swing animation", 20, 25);
        g.dispose();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Bouncing Ball Animation");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setContentPane(new BouncingBall());
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
