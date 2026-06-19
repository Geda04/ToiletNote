package panels.menu.share;

import java.awt.*;
import javax.swing.*;

import java.util.List;
import java.util.ArrayList;
import java.awt.event.ItemEvent;

import static mainProgram.ToiletNote.programWidth;
import static mainProgram.ToiletNote.programHeight;
import static mainProgram.ToiletNote.programHgap;

import toilet.Toilet;


public class ToiletShareCheckComp extends JPanel {
    private ImageIcon unchecked = new ImageIcon("Java/lecture/src/images/recordImg/checkbox_normal.png");
    private ImageIcon checked = new ImageIcon("Java/lecture/src/images/recordImg/checkbox_checked.png");
    private ImageIcon pressed = new ImageIcon("Java/lecture/src/images/recordImg/checkbox_pressed.png");
    private int width = programWidth - 2 * programHgap;
    private int height = programHeight / 20;
    private JLabel toiletName = new JLabel();
    private JLabel toiletLocation = new JLabel();
    private JCheckBox check = new JCheckBox();
    private static List<Integer> ids = new ArrayList<Integer>();
    private int id;
    public ToiletShareCheckComp(Toilet toilet, ToiletGroupList superPanel, Color color) {
        setPreferredSize(new Dimension(width, height));
        setMaximumSize(new Dimension(width, height));
        setMinimumSize(new Dimension(width, height));
        setBackground(color);
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        
        unchecked.setImage(unchecked.getImage().getScaledInstance(height / 2, height / 2, Image.SCALE_SMOOTH));
        checked.setImage(checked.getImage().getScaledInstance(height / 2, height / 2, Image.SCALE_SMOOTH));
        pressed.setImage(pressed.getImage().getScaledInstance(height / 2, height / 2, Image.SCALE_SMOOTH));

        check.setPreferredSize(new Dimension(height, height));
        check.setMaximumSize(new Dimension(height, height));
        check.setMinimumSize(new Dimension(height, height));
        check.setIcon(unchecked);
        check.setPressedIcon(pressed);
        check.setSelectedIcon(checked);
        check.setOpaque(false);
        check.setBorder(BorderFactory.createEmptyBorder());
        check.setContentAreaFilled(false);
        check.setFocusPainted(false);

        toiletName.setPreferredSize(new Dimension(width - height, height / 2));
        toiletName.setMaximumSize(new Dimension(width - height, height / 2));
        toiletName.setMinimumSize(new Dimension(width - height, height / 2));
        toiletName.setBackground(Color.WHITE);
        toiletName.setText(toilet.getName());
        toiletName.setFont(new Font("맑은 고딕", Font.BOLD, 20));

        toiletLocation.setPreferredSize(new Dimension(width - height, height / 2));
        toiletLocation.setMaximumSize(new Dimension(width - height, height / 2));
        toiletLocation.setMinimumSize(new Dimension(width - height, height / 2));
        toiletLocation.setBackground(Color.WHITE);
        toiletLocation.setText(toilet.getLocation());
        toiletLocation.setFont(new Font("맑은 고딕", Font.BOLD, 20));

        id = toilet.getId();

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.fill = GridBagConstraints.BOTH;
        add(toiletName, gbc);
        gbc.gridy = 1;
        add(toiletLocation, gbc);
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.gridheight = 2;
        add(check, gbc);

        //check Event neeeeeeeeeeed
        check.addItemListener(e -> {
            if (e.getStateChange() == ItemEvent.SELECTED) {
                ids.add(id);
            }
            else {
                ids.removeIf(i -> i == id);
            }
        });
    }
    public static void resetIds() {
        ids = new ArrayList<Integer>();
    }
    public static List<Integer> getIds() {
        return ids;
    }
    public int getId() {
        return id;
    }
    public void check() {
        check.setSelected(true);
    }
    public void uncheckable() {
        check.setEnabled(false);
    }
    public void checkable() {
        check.setEnabled(true);
    }
}