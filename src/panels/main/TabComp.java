package panels.main;

import java.awt.*;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;

import javax.swing.*;

import files.AppData;

import static mainProgram.ToiletNote.programHeight;
import static mainProgram.ToiletNote.programWidth;
import static mainProgram.ToiletNote.programHgap;


public class TabComp extends JPanel {
    private JRadioButton group = new JRadioButton();
    private JRadioButton nongroup = new JRadioButton();
    private ButtonGroup tab = new ButtonGroup();
    private ImageIcon groupNormalIcon = new ImageIcon("Java/lecture/src/images/mainImg/group_normal.png");
    private ImageIcon groupPressedIcon = new ImageIcon("Java/lecture/src/images/mainImg/group_pressed.png");
    private ImageIcon groupSelectedIcon = new ImageIcon("Java/lecture/src/images/mainImg/group_selected.png");
    private ImageIcon nongroupNormalIcon = new ImageIcon("Java/lecture/src/images/mainImg/nongroup_normal.png");
    private ImageIcon nongroupPressedIcon = new ImageIcon("Java/lecture/src/images/mainImg/nongroup_pressed.png");
    private ImageIcon nongroupSelectedIcon = new ImageIcon("Java/lecture/src/images/mainImg/nongroup_selected.png");

    public TabComp(ListComp listcomp) {
        setPreferredSize(new Dimension(programWidth, programHeight / 20));
        setMaximumSize(new Dimension(programWidth, programHeight / 20));
        setMinimumSize(new Dimension(programWidth, programHeight / 20));
        setBackground(Color.WHITE);
        setLayout(new FlowLayout(FlowLayout.LEFT, programHgap, 0));

        groupNormalIcon.setImage(groupNormalIcon.getImage().getScaledInstance((programWidth - programHgap * 3) / 2, programHeight / 20, Image.SCALE_SMOOTH));
        groupPressedIcon.setImage(groupPressedIcon.getImage().getScaledInstance((programWidth - programHgap * 3) / 2, programHeight / 20, Image.SCALE_SMOOTH));
        groupSelectedIcon.setImage(groupSelectedIcon.getImage().getScaledInstance((programWidth - programHgap * 3) / 2, programHeight / 20, Image.SCALE_SMOOTH));
        nongroupNormalIcon.setImage(nongroupNormalIcon.getImage().getScaledInstance((programWidth - programHgap * 3) / 2, programHeight / 20, Image.SCALE_SMOOTH));
        nongroupPressedIcon.setImage(nongroupPressedIcon.getImage().getScaledInstance((programWidth - programHgap * 3) / 2, programHeight / 20, Image.SCALE_SMOOTH));
        nongroupSelectedIcon.setImage(nongroupSelectedIcon.getImage().getScaledInstance((programWidth - programHgap * 3) / 2, programHeight / 20, Image.SCALE_SMOOTH));

        //tab settings
        group.setIcon(groupNormalIcon);
        group.setPressedIcon(groupPressedIcon);
        group.setSelectedIcon(groupSelectedIcon);
        nongroup.setIcon(nongroupNormalIcon);
        nongroup.setPressedIcon(nongroupPressedIcon);
        nongroup.setSelectedIcon(nongroupSelectedIcon);
        group.setFont(new Font("맑은 고딕", Font.PLAIN, 16));
        nongroup.setFont(new Font("맑은 고딕", Font.PLAIN, 16));
        group.setBorderPainted(false);
        nongroup.setBorderPainted(false);
        group.setBackground(Color.WHITE);
        nongroup.setBackground(Color.WHITE);
        tab.add(group);
        tab.add(nongroup);

        //group eventlistener
        group.addItemListener(new ItemListener() {
            public void itemStateChanged(ItemEvent event) {
                if (event.getStateChange() == ItemEvent.SELECTED) {
                    listcomp.SwitchViewToGroups();
                }
            }
        });

        //nongroup eventlistener
        nongroup.addItemListener(new ItemListener() {
            public void itemStateChanged(ItemEvent event) {
                if (event.getStateChange() == ItemEvent.SELECTED) {
                    listcomp.SwitchViewToToilets();
                }
            }
        });

        //tab group settings
        group.setPreferredSize(new Dimension((programWidth - programHgap * 3) / 2, programHeight / 20));
        group.setMaximumSize(new Dimension((programWidth - programHgap * 3) / 2, programHeight / 20));
        group.setMinimumSize(new Dimension((programWidth - programHgap * 3) / 2, programHeight / 20));
        nongroup.setPreferredSize(new Dimension((programWidth - programHgap * 3) / 2, programHeight / 20));
        nongroup.setMaximumSize(new Dimension((programWidth - programHgap * 3) / 2, programHeight / 20));
        nongroup.setMinimumSize(new Dimension((programWidth - programHgap * 3) / 2, programHeight / 20));


        add(group);
        add(nongroup);

        //set default view
        if (AppData.getInstance().getGroups().size() > 0) {
            group.setSelected(true);
            listcomp.SwitchViewToGroups();
        } else {
            nongroup.setSelected(true);
            listcomp.SwitchViewToToilets();
        }
    }
    public void lockGroups() {
        group.setEnabled(false);
        nongroup.setSelected(true);
    }
    public void unlockGroups() {
        group.setEnabled(true);
    }
    public void selectGroup() {
        group.setSelected(true);
    }
    public void selectNonGroup() {
        nongroup.setSelected(true);
    }
}