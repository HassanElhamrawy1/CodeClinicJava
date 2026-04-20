package com.hsn.peripherals;

import java.awt.Dimension;
import java.awt.MouseInfo;
import java.awt.Point;
import java.awt.Toolkit;

import org.jfugue.*;


public class MouseMusic implements Runnable 
{
	
	public Object lock = new Object();
	
	public MouseMusic() { }

	@Override
	public void run() 
	{
		while(true) 
		{
			synchronized (lock) 
			{
				while(MouseChecker.m) 
				{
					try 
					{
						lock.wait();
					} 
					catch (InterruptedException e) 
					{
						e.printStackTrace();
					}
				}
			}

			// Read Screen Dimensions and Mouse Position
            Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
            Point mousePos = MouseInfo.getPointerInfo().getLocation();

            double width = screenSize.getWidth();
			double height = screenSize.getHeight();
			
			/* The pitch changed with the Height 127 coming from the java documentation */
			int pitch = 127 - (int) (mousePos.y*127/height);
			/* The volume changed with the Width 16383 coming from the java documentation*/
			int volume = (int) (mousePos.x*16383/width);
			Player player = new Player();
			player.play("X[Volume]=" + volume + " [" + pitch + "]");
		

        
			
		}
	}
}

