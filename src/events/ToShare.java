package events;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import static mainProgram.ToiletNote.ToSharePanel;

public class ToShare extends MouseAdapter {
    @Override
    public void mouseClicked(MouseEvent e) {
        ToSharePanel();
    }
}
