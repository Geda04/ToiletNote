package events;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

import javax.swing.JTextField;

import java.awt.event.FocusListener;
import java.awt.event.FocusEvent;
import java.awt.Color;

public class SearchEvent extends KeyAdapter implements FocusListener {
    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_ENTER) {
            //search function needed;;;;;;;;;;;;;;;;;
        }
    }
    @Override
    public void focusGained(FocusEvent e) {
        JTextField tf = (JTextField) e.getComponent();
        if (tf.getText().equals("Search...")) {
            tf.setText("");
            tf.setForeground(Color.BLACK);
        }
    }
    
    @Override
    public void focusLost(FocusEvent e) {
        JTextField tf = (JTextField) e.getComponent();
        if (tf.getText().length() == 0) {
            tf.setText("Search...");
            tf.setForeground(Color.GRAY);
        }
    }
}
