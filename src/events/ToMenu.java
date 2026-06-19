package events;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import static mainProgram.ToiletNote.ToMainPanel;

public class ToMenu extends MouseAdapter {
    @Override
    public void mouseClicked(MouseEvent e) {
        ToMainPanel();
    }
    
}
