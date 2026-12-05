import javax.swing.*;
import java.awt.*;
import java.awt.event.*;


public class Raycast {
    public Raycast(double[] startPos, double[]endPos){
        JPanel ray = new JPanel(){
            @Override
            protected void paintComponent(Graphics g){
                super.paintComponent(g);
                g.setColor(Color.BLACK);
                int startposintx = startPos[0];
                int startposinty = startPos[1];
                int endPosintx = endPos[0];
                int endPosinty = endPos[1];
                g.drawLine(startposintx, startposinty endPosintx, endPosinty);
            }
        };
        ray.setBounds(0, 0,AWO.WIDTH ,AWO.HEIGHT);
        ray.setOpaque(false);
        }


}
