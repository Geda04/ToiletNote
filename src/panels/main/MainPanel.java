package panels.main;

import java.awt.*;
import javax.swing.*;

import files.AppData;

import java.awt.event.KeyListener;
import java.awt.event.MouseListener;
import java.awt.event.FocusListener;
import java.awt.event.KeyEvent;
import java.awt.event.FocusEvent;
import java.awt.event.MouseEvent;


import static mainProgram.ToiletNote.programHeight;
import static mainProgram.ToiletNote.programWidth;


import panels.suportcomp.Line;
import panels.suportcomp.ToiletComp;
import utils.Updater;

import static panels.suportcomp.SupportMethod.getChoseong;

public class MainPanel extends JPanel {
    private ListComp listcomp = new ListComp();
    private TabComp tabcomp = new TabComp(listcomp);
    private SearchComp searchcomp = new SearchComp();
    private SearchEvent searchEvent = new SearchEvent();

    public MainPanel() {
        Updater.add(this);
        //panel setting
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setPreferredSize(new Dimension(programWidth, programHeight));
        setMaximumSize(new Dimension(programWidth, programHeight));
        setMinimumSize(new Dimension(programWidth, programHeight));
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createEmptyBorder());

        add(searchcomp);
        add(new Line(2, Color.WHITE));
        add(tabcomp);
        add(listcomp);
        ((JButton)searchcomp.getComponent(0)).addMouseListener(searchEvent);
        ((JTextField)searchcomp.getComponent(1)).addKeyListener(searchEvent);
        ((JTextField)searchcomp.getComponent(1)).addFocusListener(searchEvent);
    }
    public void update() {
        listcomp.update();
        if (AppData.getInstance().getGroups().size() > 0) {
            tabcomp.selectGroup();
        }
        else {
            tabcomp.selectNonGroup();
        }
    }


    class SearchEvent implements KeyListener, FocusListener, MouseListener {
        @Override
        public void keyTyped(KeyEvent e) {
            if (e.getKeyChar() == KeyEvent.VK_ENTER) {
                if (((JTextField)e.getSource()).getText().length() > 0) {
                    String keyword = ((JTextField) e.getSource()).getText();
                    keyword = getChoseong(keyword);
                    for (Component c : listcomp.getToiletList().getComponents()) {
                        if (((ToiletComp)c).getToilet().getChoseong().contains(keyword)) {
                            ((ToiletComp)c).visible();
                        }
                        else {
                            ((ToiletComp)c).unvisible();
                        }
                    }
                    tabcomp.lockGroups();
                }
                else if (((JTextField)e.getSource()).getText().length() == 0){
                    for (Component c : listcomp.getToiletList().getComponents()) {
                        ((ToiletComp)c).visible();
                    }
                    tabcomp.unlockGroups();
                }
            }
        }

        @Override
        public void keyPressed(KeyEvent e) {

        }

        @Override
        public void keyReleased(KeyEvent e) {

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
                for (Component c : listcomp.getToiletList().getComponents()) {
                    ((ToiletComp)c).visible();
                }
                tabcomp.unlockGroups();
            }
            else {
                String keyword = ((JTextField) e.getSource()).getText();
                keyword = getChoseong(keyword);
                for (Component c : listcomp.getToiletList().getComponents()) {
                    if (((ToiletComp)c).getToilet().getChoseong().contains(keyword)) {
                        ((ToiletComp)c).visible();
                    }
                    else {
                        ((ToiletComp)c).unvisible();
                    }
                }
                tabcomp.lockGroups();
            }
        }
        @Override
        public void mouseExited(MouseEvent e) {

        }
        @Override
        public void mouseEntered(MouseEvent e) {

        }
        @Override
        public void mouseReleased(MouseEvent e) {

        }
        @Override
        public void mouseClicked(MouseEvent e) {
            searchcomp.getSearchField().setText("Search...");
            searchcomp.getSearchField().setForeground(Color.GRAY);
            for (Component c : listcomp.getToiletList().getComponents()) {
                    ((ToiletComp)c).visible();
            }
            tabcomp.unlockGroups();
        }
        @Override
        public void mousePressed(MouseEvent e) {

        }
    }
}

