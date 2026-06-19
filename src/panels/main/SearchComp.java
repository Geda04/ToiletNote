package panels.main;

import java.awt.*;
import javax.swing.*;

import events.ToTab;

import static mainProgram.ToiletNote.programHeight;
import static mainProgram.ToiletNote.programWidth;
import static mainProgram.ToiletNote.programHgap;
import static mainProgram.ToiletNote.colorTemplate;

public class SearchComp extends JPanel {
    private JButton burger = new JButton();
    private JTextField search = new JTextField("Search...");
    private ImageIcon burgerIcon = new ImageIcon("Java/lecture/src/images/mainImg/burger_normal.png");
    private ImageIcon burgerPressedIcon = new ImageIcon("Java/lecture/src/images/mainImg/burger_pressed.png");

    public SearchComp() {
        burgerIcon.setImage(burgerIcon.getImage().getScaledInstance(programHeight / 20, programHeight / 20, Image.SCALE_SMOOTH));
        burgerPressedIcon.setImage(burgerIcon.getImage().getScaledInstance(programHeight / 20, programHeight / 20, Image.SCALE_SMOOTH));
        
        //panel setting
        setPreferredSize(new Dimension(programWidth, programHeight / 20));
        setMaximumSize(new Dimension(programWidth, programHeight / 20));
        setMinimumSize(new Dimension(programWidth, programHeight / 20));
        setBackground(Color.WHITE);
        setLayout(new FlowLayout(FlowLayout.LEFT, programHgap, 0));
        //burger setting
        burger.setPreferredSize(new Dimension(programHeight / 20, programHeight / 20));
        burger.setMaximumSize(new Dimension(programHeight / 20, programHeight / 20));
        burger.setMinimumSize(new Dimension(programHeight / 20, programHeight / 20));
        burger.addMouseListener(new ToTab());
        burger.setIcon(burgerIcon);
        burger.setPressedIcon(burgerPressedIcon);
        burger.setOpaque(false);
        burger.setBorderPainted(false);
        burger.setContentAreaFilled(false);
        burger.setFocusPainted(false);
        //search setting
        search.setPreferredSize(new Dimension(programWidth - programHeight / 20 - 3 * programHgap, programHeight / 20));
        search.setMaximumSize(new Dimension(programWidth - programHeight / 20 - 3 * programHgap, programHeight / 20));
        search.setMinimumSize(new Dimension(programWidth - programHeight / 20 - 3 * programHgap, programHeight / 20));
        search.setBackground(colorTemplate[1]);
        search.setForeground(Color.GRAY);
        search.setBorder(BorderFactory.createEmptyBorder(0, programHgap, 0, programHgap));
        search.setFont(new Font("맑은 고딕", Font.PLAIN, 16));
        //add components
        add(burger);
        add(search);
    }
    public JTextField getSearchField() {
        return search;
    } 
}
