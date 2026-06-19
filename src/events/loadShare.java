package events;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import files.FileManager;

public class loadShare extends MouseAdapter {
    @Override
    public void mouseClicked(MouseEvent e) {
        FileManager.getShareData();
    }
}
