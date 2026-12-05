import javax.swing.*;
import java.awt.*;

public class Player {

    double x = 100.0;
    double y = 100.0;

    double width = 100.0;
    double height = 100.0;

    double speed = 5.0;

    String shape = "square";

    JLabel sprite;

    public Player() {
        sprite = new JLabel();
        updateSprite();
    }

    public void updateSprite() {

        ImageIcon image = new ImageIcon(
                "assets/" + shape + ".png"
        );

        // Check that the image exists
        if (image.getIconWidth() == -1) {
            System.out.println("Could not load: " + shape);
            return;
        }

        Image resized = image.getImage().getScaledInstance(
                (int) width,
                (int) height,
                Image.SCALE_SMOOTH
        );

        sprite.setIcon(new ImageIcon(resized));

        sprite.setBounds(
                (int) Math.round(x),
                (int) Math.round(y),
                (int) width,
                (int) height
        );
    }

    public void move(double dx, double dy) {

        x += dx;
        y += dy;

        sprite.setLocation(
                (int) Math.round(x),
                (int) Math.round(y)
        );
    }
}