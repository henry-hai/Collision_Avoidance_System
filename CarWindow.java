import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.util.*;

/**
 * CarWindow.java — Swing shell around CarWorld.
 *
 * THREAD-SAFETY SUMMARY:
 * - ALL UI CONSTRUCTION/STANDARD EVENT HANDLERS RUN ON THE EDT.
 * - BUTTON LISTENERS CALL CarWorld.addCar, WHICH USES invokeLater TO STAY ON THE EDT
 *   WHILE THE CAR THREADS THEMSELVES RUN IN PARALLEL.
 */
public class CarWindow extends JFrame {

    CarWorld display;
    JButton addLeft;
    JButton addRight;

    public CarWindow() {
	
	Container c = getContentPane();
	
        c.setLayout(new BorderLayout());
        display = new CarWorld();


        c.add("Center",display);
        addLeft = new JButton("Add Left");
        addRight = new JButton("Add Right");
	
        addLeft.addActionListener(new ActionListener() {
		public void actionPerformed(ActionEvent e) {
		    display.addCar(Car.REDCAR);
		}
	    }
				  );

        addRight.addActionListener(new ActionListener() {
		public void actionPerformed(ActionEvent e) {
		    display.addCar(Car.BLUECAR);
		}
	    }
				   );

       
        JPanel p1 = new JPanel();
        p1.setLayout(new FlowLayout());
        p1.add(addLeft);
        p1.add(addRight);
        c.add("South",p1);
	setDefaultCloseOperation(EXIT_ON_CLOSE);
    }
    
}
