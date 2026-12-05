import javax.swing.*;
import java.awt.*;
import javax.swing.*;
public class Wall {
    int[] wallBounds = {100, 100, 250, 30};
    JPanel wall = new JPanel();

    public Wall (){
        wall.setBackground(Color.DARK_GRAY);
        wall.setBounds(wallBounds[0],wallBounds[1],wallBounds[2],wallBounds[3]);
    }


}
