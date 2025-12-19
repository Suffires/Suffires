package main.java.com.browser.ui;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JToolBar;


public class TopBar extends JToolBar {

    JTextField serchBar  ;
    ImageIcon back_path , forword_path , refresh_path ;
    JLabel back_icon , forward_icon, refresh_icon ;


  public TopBar() {

    back_path = new ImageIcon() ;    forword_path = new ImageIcon() ; refresh_path = new ImageIcon() ;

    back_icon = new JLabel(back_path); forward_icon = new JLabel(forword_path); refresh_icon = new JLabel(refresh_path);

    serchBar = new JTextField() ;

         setFloatable(false);

         add(back_icon) ;
         add(forward_icon) ;
         add(refresh_icon) ;
         add(serchBar) ;
    }
    
}
