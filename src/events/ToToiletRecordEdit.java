package events;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import static mainProgram.ToiletNote.ToToiletRecordEditPanel;

public class ToToiletRecordEdit extends MouseAdapter {
    @Override
    public void mouseClicked(MouseEvent e) {
        ToToiletRecordEditPanel();
    }
}
