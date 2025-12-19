package main.java.com.browser.engine;

import javafx.application.Platform;
import javafx.embed.swing.JFXPanel;
import javafx.scene.Scene;
import javafx.scene.web.WebEngine;
import javafx.scene.web.WebView;

public class webLoder extends JFXPanel {

    public webLoder() {

        Platform.runLater(new Runnable() {

            

            @Override
            public void run() {

                WebView view = new WebView() ;
                WebEngine engine = view.getEngine() ;

                engine.setJavaScriptEnabled(true) ;

                engine.load("https://www.google.com");

                
                    setScene(new Scene(view));
                // TODO Auto-generated method stub
                throw new UnsupportedOperationException("Unimplemented method 'run'");

              
            }
            
        });

    }
    
}
