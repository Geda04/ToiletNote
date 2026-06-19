package panels.suportcomp;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.*;

import files.AppData;
import toilet.ToiletGroup;
import utils.Updater;

import static mainProgram.ToiletNote.programHeight;
import static mainProgram.ToiletNote.programWidth;

public class GroupComp_edit extends JPanel {
    private JLabel groupName = new JLabel();
    private JLabel groupCount = new JLabel();
    private JButton groupEditButton = new JButton();
    private JButton groupRemoveButton = new JButton();
    private boolean sure = false;
    private ImageIcon groupEditNormal = new ImageIcon("Java/lecture/src/images/listImg/edit_normal.png");
    private ImageIcon groupEditpressed = new ImageIcon("Java/lecture/src/images/listImg/edit_pressed.png");
    private ImageIcon groupSureNormal = new ImageIcon("Java/lecture/src/images/listImg/remove_sure_normal.png");
    private ImageIcon groupSurepressed = new ImageIcon("Java/lecture/src/images/listImg/remove_sure_pressed.png");
    private ImageIcon groupRemoveNormal = new ImageIcon("Java/lecture/src/images/listImg/remove_normal.png");
    private ImageIcon groupRemovepressed = new ImageIcon("Java/lecture/src/images/listImg/remove_pressed.png");
    private int width = programWidth;
    private int height = programHeight / 10;
    private ToiletGroup group;

    public GroupComp_edit(ToiletGroup g, Color color) {
        group = g;
        setPreferredSize(new Dimension(width, height));
        setMaximumSize(new Dimension(width, height));
        setMinimumSize(new Dimension(width, height));
        setBackground(color);
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        //img resize
        groupEditNormal.setImage(groupEditNormal.getImage().getScaledInstance(height / 2, height / 2, Image.SCALE_SMOOTH));
        groupEditpressed.setImage(groupEditpressed.getImage().getScaledInstance(height / 2, height / 2, Image.SCALE_SMOOTH));
        groupSureNormal.setImage(groupSureNormal.getImage().getScaledInstance(height / 2, height / 2, Image.SCALE_SMOOTH));
        groupSurepressed.setImage(groupSurepressed.getImage().getScaledInstance(height / 2, height / 2, Image.SCALE_SMOOTH));
        groupRemoveNormal.setImage(groupRemoveNormal.getImage().getScaledInstance(height / 2, height / 2, Image.SCALE_SMOOTH));
        groupRemovepressed.setImage(groupRemovepressed.getImage().getScaledInstance(height / 2, height / 2, Image.SCALE_SMOOTH));

        //comp settings
        groupName.setText(group.getGroupName());
        groupName.setPreferredSize(new Dimension(width - 2 * height, height / 2));
        groupName.setMaximumSize(new Dimension(width - 2 * height, height/2));
        groupName.setMinimumSize(new Dimension(width - 2 * height, height/2));
        groupName.setAlignmentX(JLabel.LEFT_ALIGNMENT);
        groupName.setAlignmentX(Component.LEFT_ALIGNMENT);
        groupName.setFont(new Font("맑은 고딕", Font.PLAIN, 26));

        groupCount.setText("화장실: " + group.getSize() + "개");
        groupCount.setPreferredSize(new Dimension(width - 2 * height, height / 2));
        groupCount.setMaximumSize(new Dimension(width - 2 * height, height/2));
        groupCount.setMinimumSize(new Dimension(width - 2 * height, height/2));
        groupCount.setAlignmentX(JLabel.LEFT_ALIGNMENT);
        groupCount.setAlignmentX(Component.LEFT_ALIGNMENT);
        groupCount.setFont(new Font("맑은 고딕", Font.PLAIN, 20));

        groupEditButton.setPreferredSize(new Dimension(height / 2, height / 2));
        groupEditButton.setMaximumSize(new Dimension(height / 2, height / 2));
        groupEditButton.setMinimumSize(new Dimension(height / 2, height / 2));
        groupEditButton.setIcon(groupEditNormal);
        groupEditButton.setPressedIcon(groupEditpressed);
        groupEditButton.setOpaque(false);
        groupEditButton.setBorderPainted(false);
        groupEditButton.setContentAreaFilled(false);
        groupEditButton.setFocusPainted(false);

        groupRemoveButton.setPreferredSize(new Dimension(height / 2, height / 2));
        groupRemoveButton.setMaximumSize(new Dimension(height / 2, height / 2));
        groupRemoveButton.setMinimumSize(new Dimension(height / 2, height / 2));
        groupRemoveButton.setIcon(groupRemoveNormal);
        groupRemoveButton.setPressedIcon(groupRemovepressed);
        groupRemoveButton.setOpaque(false);
        groupRemoveButton.setBorderPainted(false);
        groupRemoveButton.setContentAreaFilled(false);
        groupRemoveButton.setFocusPainted(false);
        groupRemoveButton.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                isRemoveSure();
            }
        });

        //information comp settings
        gbc.gridx = 0;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.BOTH;

        gbc.gridy = 0;
        add(groupName, gbc);
        gbc.gridy = 1;
        add(groupCount, gbc);

        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.gridheight = 2;
        gbc.fill = GridBagConstraints.NONE;
        add(groupEditButton, gbc);

        gbc.gridx = 2;
        add(groupRemoveButton, gbc);
    }
    public ToiletGroup getGroup() {
        return group;
    }
    public void isRemoveSure() {
        if (!sure) {
            sure = true;
            groupRemoveButton.setIcon(groupSureNormal);
            groupRemoveButton.setPressedIcon(groupSurepressed);
            Timer timer = new Timer(1000, e -> {
            groupRemoveButton.setIcon(groupRemoveNormal);
            groupRemoveButton.setPressedIcon(groupRemovepressed);
            sure = false;
        });
        timer.setRepeats(false);
        timer.start();
        }
        else {
            AppData.getInstance().popGroup(group.getGroupName());
            Updater.update();
        }
    }
}
