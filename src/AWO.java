import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class AWO {

    // Window dimensions
    static final int WIDTH = 1280;
    static final int HEIGHT = 960;

    // Track which keys are being held
    static boolean up = false;
    static boolean down = false;
    static boolean left = false;
    static boolean right = false;

    protected

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> startGame());
    }

    public static void startGame() {

        // Create window
        JFrame frame = new JFrame("AWO");

        frame.setSize(WIDTH, HEIGHT);
        frame.setLayout(null);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().setBackground(Color.WHITE);
        frame.setLocationRelativeTo(null);

        // Create button
        JButton button = new JButton("???");

        button.setBounds(WIDTH / 2 - 75, 10, 150, 40);
        button.setFocusable(false);

        // Create player
        Player player = new Player();

        frame.add(button);
        frame.add(player.sprite);
        Raycast raycast = new Raycast();

        // Keyboard detection
        frame.addKeyListener(new KeyAdapter() {

            @Override
            public void keyPressed(KeyEvent e) {

                switch (e.getKeyCode()) {

                    case KeyEvent.VK_UP:
                        up = true;
                        break;

                    case KeyEvent.VK_DOWN:
                        down = true;
                        break;

                    case KeyEvent.VK_LEFT:
                        left = true;
                        break;

                    case KeyEvent.VK_RIGHT:
                        right = true;
                        break;
                }
            }

            @Override
            public void keyReleased(KeyEvent e) {

                switch (e.getKeyCode()) {

                    case KeyEvent.VK_UP:
                        up = false;
                        break;

                    case KeyEvent.VK_DOWN:
                        down = false;
                        break;

                    case KeyEvent.VK_LEFT:
                        left = false;
                        break;

                    case KeyEvent.VK_RIGHT:
                        right = false;
                        break;
                }
            }
        });

        // Stop movement when window loses focus
        frame.addWindowFocusListener(new WindowAdapter() {

            @Override
            public void windowLostFocus(WindowEvent e) {
                up = false;
                down = false;
                left = false;
                right = false;
            }
        });

        // Game loop: approximately 60 FPS
        Timer gameLoop = new Timer(16, e -> {

            double dx = 0;
            double dy = 0;

            if (up) {
                dy -= 1;
            }

            if (down) {
                dy += 1;
            }

            if (left) {
                dx -= 1;
            }

            if (right) {
                dx += 1;
            }

            // Normalize diagonal movement
            double magnitude = Math.sqrt(dx * dx + dy * dy);

            if (magnitude > 0) {

                dx /= magnitude;
                dy /= magnitude;

                player.move(
                        dx * player.speed,
                        dy * player.speed
                );
            }
        });

        // Button functionality
        button.addActionListener(e -> {

            if (frame.getContentPane().getBackground()
                    .equals(Color.WHITE)) {

                frame.getContentPane().setBackground(Color.BLUE);

                player.shape = "triangle";
                player.speed += 1.0;

            } else {

                frame.getContentPane().setBackground(Color.WHITE);

                player.shape = "square";
            }

            player.updateSprite();
            frame.requestFocusInWindow();
        });

        // Display window
        frame.setFocusable(true);
        frame.setVisible(true);
        frame.requestFocusInWindow();

        // Start game loop
        gameLoop.start();
    }

    // Collision detection method
    public static boolean iscolliding(
            Rectangle objPos1,
            Rectangle objPos2
    ) {
        return objPos1.intersects(objPos2);
    }
}