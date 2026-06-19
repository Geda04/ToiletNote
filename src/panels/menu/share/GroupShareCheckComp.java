package panels.menu.share;

import java.awt.*;
import javax.swing.*;

import java.util.List;
import java.util.ArrayList;
import java.awt.event.ItemEvent;

import static mainProgram.ToiletNote.programWidth;
import static mainProgram.ToiletNote.programHeight;
import static mainProgram.ToiletNote.programHgap;

import toilet.ToiletGroup;


public class GroupShareCheckComp extends JPanel {
    private ImageIcon unchecked = new ImageIcon("Java/lecture/src/images/recordImg/checkbox_normal.png");
    private ImageIcon checked = new ImageIcon("Java/lecture/src/images/recordImg/checkbox_checked.png");
    private ImageIcon pressed = new ImageIcon("Java/lecture/src/images/recordImg/checkbox_pressed.png");
    private int width = programWidth - 2 * programHgap;
    private int height = programHeight / 20;
    private JLabel groupName = new JLabel();
    private JLabel groupCount = new JLabel();
    private JCheckBox check = new JCheckBox();
    private static List<String> names = new ArrayList<String>();
    private String name;
    public GroupShareCheckComp(ToiletGroup group, ToiletGroupList superPanel,Color color) {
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

        groupName.setPreferredSize(new Dimension(width - height, height / 2));
        groupName.setMaximumSize(new Dimension(width - height, height / 2));
        groupName.setMinimumSize(new Dimension(width - height, height / 2));
        groupName.setBackground(Color.WHITE);
        groupName.setText(group.getGroupName());
        groupName.setFont(new Font("맑은 고딕", Font.BOLD, 20));

        groupCount.setPreferredSize(new Dimension(width - height, height / 2));
        groupCount.setMaximumSize(new Dimension(width - height, height / 2));
        groupCount.setMinimumSize(new Dimension(width - height, height / 2));
        groupCount.setBackground(Color.WHITE);
        groupCount.setText(group.getToiletIds().size() + "개 화장실");
        groupCount.setFont(new Font("맑은 고딕", Font.BOLD, 20));

        name = group.getGroupName();

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.fill = GridBagConstraints.BOTH;
        add(groupName, gbc);
        gbc.gridy = 1;
        add(groupCount, gbc);
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.gridheight = 2;
        add(check, gbc);

        //check Event neeeeeeeeeeed
        check.addItemListener(e -> {
            if (e.getStateChange() == ItemEvent.SELECTED) {
                names.add(name);
                superPanel.setChecks(group.getToiletIds());
            }
            else {
                names.removeIf(i -> i.equals(name));
                superPanel.setchackable(group.getToiletIds());
            }
        });
    }
    public static void resetNames() {
        names = new ArrayList<String>();
    }
    public static List<String> getNames() {
        return names;
    }
    public String getName() {
        return name;
    }
    public void check() {
        check.setSelected(true);
    }
}