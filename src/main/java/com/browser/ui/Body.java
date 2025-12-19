package main.java.com.browser.ui;

import javax.swing.JFrame;

import main.java.com.browser.engine.webLoder;

import java.awt.*;

class Body extends JFrame {

    public static void main(String [] args) {

        new Body() ;

    }

    Body() {

        setLayout(new BorderLayout());
        add(new TopBar() , BorderLayout.NORTH) ;
        add(new webLoder() , BorderLayout.CENTER);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500,500) ;
        setVisible(true) ;
        memoryStatus();

    }

    void memoryStatus() {
        Runtime runtime = Runtime.getRuntime();

        new Thread(() -> {
            while (true) {
                long usedMem = runtime.totalMemory() - runtime.freeMemory();
                System.out.println("Used Memory: " + usedMem / (1024 * 1024) + " MB");
                try {
                    Thread.sleep(2000); // log every 2 seconds
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }).start();



    }
    
}
