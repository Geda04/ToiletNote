package panels.menu.groupRecordEdit;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.*;
import java.util.List;


import panels.menu.TopComp;
import toilet.ToiletGroup;
import utils.Updater;
import files.AppData;
import panels.suportcomp.GroupComp_edit;
import events.ToTab;

import static mainProgram.ToiletNote.programHeight;
import static mainProgram.ToiletNote.programWidth;
import static mainProgram.ToiletNote.programHgap;
import static mainProgram.ToiletNote.colorTemplate;



public class GroupListComp extends JPanel {
    private TopComp topComp = new TopComp("그룹 편집");
    private GroupList groupList = new GroupList();
    private AddComp addComp = new AddComp();
    private GroupRecordEditPanel parent;
    public GroupListComp(GroupRecordEditPanel parent) {
        this.parent = parent;
        Updater.add(this);
        setPreferredSize(new Dimension(programWidth, programHeight));
        setMaximumSize(new Dimension(programWidth, programHeight));
        setMinimumSize(new Dimension(programWidth, programHeight));
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBackground(Color.WHITE);



        add(topComp);
        add(groupList);
        add(addComp);

        //events
        topComp.getComponent(0).addMouseListener(new ToTab());
        addComp.getComponent(0).addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                parent.ToRecordPanel();
            }
        });
        if (AppData.getInstance().getToilets().size() != 0)
            for (Component c : groupList.getList().getComponents()) {
                ((GroupComp_edit)c).getComponent(2).addMouseListener(new MouseAdapter() {
                    @Override
                    public void mouseClicked(MouseEvent e) {
                        parent.ToEditPanel(((GroupComp_edit)c).getGroup().getGroupName());
                    }
                });
            }
    }
    public void update() {
        groupList.update();
        if (AppData.getInstance().getToilets().size() != 0)
            for (Component c : groupList.getList().getComponents()) {
                ((GroupComp_edit)c).getComponent(2).addMouseListener(new MouseAdapter() {
                    @Override
                    public void mouseClicked(MouseEvent e) {
                        parent.ToEditPanel(((GroupComp_edit)c).getGroup().getGroupName());
                    }
                });
            }
    }
}







class GroupList extends JScrollPane {
    private GroupC list = new GroupC();
    private NoGroup noGroup = new NoGroup();
    public GroupList() {
        getVerticalScrollBar().setUnitIncrement(30);
        setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createEmptyBorder());
        if (AppData.getInstance().getGroups().size() == 0)
            getViewport().setView(noGroup);
        else
            getViewport().setView(list);
    }
    public void update() {
        list = new GroupC();
        if (AppData.getInstance().getGroups().size() == 0)
            getViewport().setView(noGroup);
        else
            getViewport().setView(list);
    }
    public GroupC getList() {
        return list;
    }
}






class GroupC extends JPanel {
    private List<ToiletGroup> groups = AppData.getInstance().getGroups();
    public GroupC() {
        setPreferredSize(new Dimension(programWidth, programHeight * 9 / 10));
        setMaximumSize(new Dimension(programWidth, programHeight * 9 / 10));
        setMinimumSize(new Dimension(programWidth, programHeight * 9 / 10));
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createEmptyBorder());
        int count = 0;
        Color[] colors = {Color.WHITE, colorTemplate[1]};
        for (ToiletGroup group : groups) {
            GroupComp_edit newComp = new GroupComp_edit(group, colors[count % colors.length]);
            add(newComp);
            count++;
        }
    }
}





class NoGroup extends JLabel {
    public NoGroup() {
        setText("No Group");
        setPreferredSize(new Dimension(programWidth, programHeight * 9 / 10));
        setMaximumSize(new Dimension(programWidth, programHeight * 9 / 10));
        setMinimumSize(new Dimension(programWidth, programHeight * 9 / 10));
        setHorizontalAlignment(JLabel.CENTER);
        setVerticalAlignment(JLabel.CENTER);
        setBorder(BorderFactory.createEmptyBorder());
        setBackground(Color.GRAY);
        setForeground(Color.LIGHT_GRAY);
    }
}





class AddComp extends JPanel {
    ImageIcon normal = new ImageIcon("Java/lecture/src/images/recordImg/new_group_normal.png");
    ImageIcon pressed = new ImageIcon("Java/lecture/src/images/recordImg/new_group_pressed.png");
    private JButton summitButton = new JButton(normal);
    public AddComp() {
        setPreferredSize(new Dimension(programWidth, programHeight / 20));
        setMaximumSize(new Dimension(programWidth, programHeight / 20));
        setMinimumSize(new Dimension(programWidth, programHeight / 20));
        setBackground(Color.WHITE);
        setLayout(new FlowLayout(FlowLayout.LEFT, programHgap, 0));
        summitButton.setPreferredSize(new Dimension(programWidth - 2 * programHgap, programHeight / 20));
        summitButton.setMaximumSize(new Dimension(programWidth - 2 * programHgap, programHeight / 20));
        summitButton.setMinimumSize(new Dimension(programWidth - 2 * programHgap, programHeight / 20));
        summitButton.setPressedIcon(pressed);
        summitButton.setOpaque(false);
        summitButton.setBorder(BorderFactory.createEmptyBorder());
        summitButton.setContentAreaFilled(false);
        summitButton.setFocusPainted(false);
        add(summitButton);
    }
}