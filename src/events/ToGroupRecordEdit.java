package events;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import static mainProgram.ToiletNote.ToGroupRecordEditPanel;

public class ToGroupRecordEdit extends MouseAdapter {
    @Override
    public void mouseClicked(MouseEvent e) {
        ToGroupRecordEditPanel();
    }
}
