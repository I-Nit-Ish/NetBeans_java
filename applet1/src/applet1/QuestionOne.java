package applet1;
import java.applet.*;
import java.awt.*;
import java.applet.Applet;

/**
 *
 * @author Nitish Deogam
 */
public class QuestionOne extends Applet {
public void init() 
    {
         setSize(1000,1000);
         setBackground(Color.LIGHT_GRAY);
    }
    
     public void paint(Graphics g)
    {
         int x1[] = { 200, 250, 300, 300, 200 };
         int y1[] = { 200, 150, 200, 300, 300 };
         g.setColor(Color.BLUE); 
         g.fillPolygon (x1, y1, 3);
         g.fillRect(200, 225, 100, 75);
         g.setColor(Color.BLUE); 
         g.fillRect(200, 325, 35, 65);
         g.fillRect(265, 325, 35, 65);
    }
}
   