package panels.tab;

import java.awt.*;
import javax.swing.*;
import panels.suportcomp.Line;
import utils.Updater;

import static mainProgram.ToiletNote.programHeight;
import static mainProgram.ToiletNote.programWidth;
import static mainProgram.ToiletNote.programHgap;

public class TabPanel extends JPanel {
    private LeftComp leftComp;
    public TabPanel() {
        Updater.add(this);
        setPreferredSize(new Dimension(programWidth, programHeight));
        setMaximumSize(new Dimension(programWidth, programHeight));
        setMinimumSize(new Dimension(programWidth, programHeight));
        setBackground(Color.WHITE);
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        add(new BackComp());
        add(new Line(1));
        add(new InforComp());
        add(new Line(14));
        add(new MenuComp());
        add(new Line(14));
        leftComp = new LeftComp();
        add(leftComp);
    }
    public void update() {
        remove(leftComp);
        leftComp = new LeftComp();
        add(leftComp);
        revalidate();
        repaint();
    }

    class BackComp extends JPanel {
        private ImageIcon normal = new ImageIcon("Java/lecture/src/images/staticImg/back_normal.png");
        private ImageIcon pressed = new ImageIcon("Java/lecture/src/images/staticImg/back_hover.png");
        private JButton backButton = new JButton(normal);
        public BackComp() {
            setPreferredSize(new Dimension(programWidth, programHeight / 20));
            setMaximumSize(new Dimension(programWidth, programHeight / 20));
            setMinimumSize(new Dimension(programWidth, programHeight / 20));
            setBackground(Color.WHITE);
            setLayout(new FlowLayout(FlowLayout.LEFT, programHgap, 0));
            normal.setImage(normal.getImage().getScaledInstance(programHeight / 20, programHeight / 20, Image.SCALE_SMOOTH));
            pressed.setImage(pressed.getImage().getScaledInstance(programHeight / 20, programHeight / 20, Image.SCALE_SMOOTH));
            backButton.setPressedIcon(pressed);
            backButton.setPreferredSize(new Dimension(programHeight / 20, programHeight / 20));
            backButton.setMaximumSize(new Dimension(programHeight / 20, programHeight / 20));
            backButton.setMinimumSize(new Dimension(programHeight / 20, programHeight / 20));
            backButton.setOpaque(false);
            backButton.setBorder(BorderFactory.createEmptyBorder());
            backButton.setContentAreaFilled(false);
            backButton.setFocusPainted(false);

            backButton.addMouseListener(new events.ToMenu());

            add(backButton);
        }
    }
}