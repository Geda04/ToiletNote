package events;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import static mainProgram.ToiletNote.ToTabPanel;

public class ToTab extends MouseAdapter {
    @Override
    public void mouseClicked(MouseEvent e) {
        ToTabPanel();
    }
}
