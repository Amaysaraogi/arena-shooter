// basics.java
//
// Set up and run some basic Java graphics
// @author: phaskell


////// Imports
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.Color;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.Timer;


////// Class definitions

/** class basics
 *
 * Uses Swing library components to:
 * - create a JFrame
 * - create a JPanel
 * - add a JButton
 * - set up an Event Handler for the JButton
 * - register the Event Handler as a handler for the JButton events
 * And that is it. When the events happen, the Event Handler runs.
 */
public class basics
	implements
		ActionListener // an Interface that handles events from many Swing GUI components
{
	int pressCount = 0; // how many times has our button been pressed?

	/** GraphicsProgram constructor
	 *
	 * Does the actual GUI setup.
	 */
	basics() {
		// Create a JFrame and configure it.
		JFrame jf = new JFrame("Hi Sparky!");
		jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

		// Create an empty blank JPanel and give it a size.
		JPanel jp = new JPanel();
		jp.setPreferredSize(new Dimension(700, 500));
		jp.setBackground(new Color(240, 200, 40));

		// Create a JButton, register an Event Handler, and add the button to our JPanel.
		JButton jb = new JButton("press here");
		jb.addActionListener(this); // the Event Handler for button presses
		jb.setActionCommand("press here"); // A name for events from this JButton
		jp.add(jb);

		// Add the JPanel to the JFrame, make the JFrame visible, and let it run.
		jf.add(jp); // insert JPanel into JFrame
		jf.pack(); // set size of top-level window based on its contents
		jf.setVisible(true);

		// Set up and start Timer.
		Timer theTimer = new Timer(500, this);
		theTimer.setActionCommand("Timer"); // A name for events from the Timer
		theTimer.start();
	}

	/** actionPerformed()
	 *
	 * actionPerformed() is called by the Swing library whenever an event occurs that this
	 * object subscribes to.
	 * This object subscribes to other objects' events through other objects' calls to
	 * addActionListener().
	 *
	 * actionPerformed is an abstract method of ActionListener.
	 */
	public void actionPerformed(ActionEvent ae) {
		if (ae.getActionCommand().equals("press here")) {
			System.out.printf("Button pressed\n");
		} else if (ae.getActionCommand().equals("Timer")) {
			System.out.print(".");
		}
	}

	static public void main(String[] args) {
		basics sc = new basics();
	}

} // end class basics
