package panels.menu.toiletRecordEdit;

import java.awt.*;
import javax.swing.*;

import static mainProgram.ToiletNote.programHeight;
import static mainProgram.ToiletNote.programWidth;

public class ToiletRecordEditPanel extends JPanel {
    private CardLayout cardLayout = new CardLayout();
    private ToiletListComp toiletList = new ToiletListComp(this);
    private ToiletRecordEditComp record = new ToiletRecordEditComp(this);
    private ToiletRecordEditComp edit;
    public ToiletRecordEditPanel() {
        setPreferredSize(new Dimension(programWidth, programHeight));
        setMaximumSize(new Dimension(programWidth, programHeight));
        setMinimumSize(new Dimension(programWidth, programHeight));
        setBackground(Color.WHITE);
        setLayout(cardLayout);
        add(toiletList, "toiletList");
        add(record, "record");
        cardLayout.show(this,"toiletList");
    }

    public void ToToiletListPanel() {
        cardLayout.show(this, "toiletList");
        edit = null;
    }
    public void fromEditToToiletListPanel() {
        cardLayout.show(this, "toiletList");
        if (edit != null) {
            remove(edit);
            edit = null;
        }
    }
    public void ToRecordPanel() {
        cardLayout.show(this, "record");
    }
    public void ToEditPanel(int id) {
        edit = new ToiletRecordEditComp(id, this);
        add(edit, "edit");
        cardLayout.show(this, "edit");
    }
}
