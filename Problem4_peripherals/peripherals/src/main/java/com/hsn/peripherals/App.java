package com.hsn.peripherals;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
    	new Thread(new MouseChecker()).start();
    }
}
