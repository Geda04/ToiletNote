package panels.suportcomp;

import java.awt.*;
import javax.swing.*;
import static mainProgram.ToiletNote.programWidth;

public class Line extends JPanel {
    public Line(int height) {
        setBackground(Color.LIGHT_GRAY);
        setPreferredSize(new Dimension(programWidth, height));
        setMaximumSize(new Dimension(programWidth, height));
        setMinimumSize(new Dimension(programWidth, height));
    }
    public Line(int height, int hgap) {
        setBackground(Color.LIGHT_GRAY);
        setPreferredSize(new Dimension(programWidth - 2 * hgap, height));
        setMaximumSize(new Dimension(programWidth - 2 * hgap, height));
        setMinimumSize(new Dimension(programWidth - 2 * hgap, height));
    }
    public Line(int height, Color color) {
        setBackground(color);
        setPreferredSize(new Dimension(programWidth, height));
        setMaximumSize(new Dimension(programWidth, height));
        setMinimumSize(new Dimension(programWidth, height));
    }
}
