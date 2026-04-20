package com.hsn.peripherals;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JPanel;


public class MouseChecker extends JPanel implements MouseListener, Runnable 
{
	
	private static final long serialVersionUID = 1L;
	
	public static boolean m = true;
	
	public MouseMusic music;
	
	public MouseChecker() { }
	
	public void mousePressed(MouseEvent e) 
	{
		m = false;
		synchronized (music.lock) 
		{
			music.lock.notifyAll();
		}
	}
	
	public void mouseReleased(MouseEvent e) 
	{
		m = true;
		synchronized (music.lock) 
		{
			music.lock.notifyAll();
		}
	}

	@Override
	public void mouseClicked(MouseEvent paramMouseEvent) { }

	@Override
	public void mouseEntered(MouseEvent paramMouseEvent) { }

	@Override
	public void mouseExited(MouseEvent paramMouseEvent) { }

	@Override
	public void run() 
	{
		/* Create the main application window titled "MouseMusic" */
	    JFrame frame = new JFrame("MouseMusic");
	    
	    /* Close the application when the window is closed */
	    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	    
	    /* Set this panel (MouseChecker) as the content of the window */
	    JComponent newContentPane = this;
	    newContentPane.setOpaque(true); /* Make the panel visible (not transparent) */
	    frame.setContentPane(newContentPane);
	    
	    /* Make the window Full Screen */
	    frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
	    
	    /* Adjust window size to fit its content */
	    frame.pack();
	    
	    /* Show the window */
	    frame.setVisible(true);
	    
	    /* Register this class to listen for mouse click events */
	    addMouseListener(this);
	    
	    /* Create the MouseMusic object responsible for playing notes */
	    music = new MouseMusic();
	    
	    /* Start the MouseMusic on a separate thread so it runs in parallel */
	    new Thread(music).start();
	}
}

