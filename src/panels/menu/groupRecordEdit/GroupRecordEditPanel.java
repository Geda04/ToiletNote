package panels.menu.groupRecordEdit;

import java.awt.*;
import javax.swing.*;

import static mainProgram.ToiletNote.programHeight;
import static mainProgram.ToiletNote.programWidth;

public class GroupRecordEditPanel extends JPanel {
    private CardLayout cardLayout = new CardLayout();
    private GroupListComp groupList = new GroupListComp(this);
    private GroupRecordEditComp record = new GroupRecordEditComp(this);
    private GroupRecordEditComp edit;
    public GroupRecordEditPanel() {
        setPreferredSize(new Dimension(programWidth, programHeight));
        setMaximumSize(new Dimension(programWidth, programHeight));
        setMinimumSize(new Dimension(programWidth, programHeight));
        setBackground(Color.WHITE);
        setLayout(cardLayout);
        add(groupList, "groupList");
        add(record, "record");
        cardLayout.show(this,"groupList");
    }
    public void ToGroupListPanel() {
        cardLayout.show(this, "groupList");
        edit = null;
    }
    public void fromEditToGroupListPanel() {
        cardLayout.show(this, "groupList");
        if (edit != null) {
            
            remove(edit);
            edit = null;
        }
    }
    public void ToRecordPanel() {
        cardLayout.show(this, "record");
    }
    public void ToEditPanel(String name) {
        edit = new GroupRecordEditComp(name, this);
        add(edit, "edit");
        cardLayout.show(this, "edit");
    }
}
