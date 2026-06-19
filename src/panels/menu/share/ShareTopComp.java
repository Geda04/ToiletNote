package panels.menu.share;

import java.awt.*;
import javax.swing.*;

import static mainProgram.ToiletNote.programHeight;
import static mainProgram.ToiletNote.programWidth;
import static mainProgram.ToiletNote.programHgap;


public class ShareTopComp extends JPanel {
    private ImageIcon normal = new ImageIcon("Java/lecture/src/images/staticImg/back_normal.png");
    private ImageIcon pressed = new ImageIcon("Java/lecture/src/images/staticImg/back_hover.png");
    private ImageIcon loadNormal = new ImageIcon("Java/lecture/src/images/shareLoadImg/load_btn_normal.png");
    private ImageIcon loadPressed = new ImageIcon("Java/lecture/src/images/shareLoadImg/load_btn_pressed.png");
    private JButton backButton = new JButton(normal);
    private JLabel titleLabel = new JLabel();
    private JButton loadButton = new JButton(loadNormal);
    public ShareTopComp(String title) {
        setPreferredSize(new Dimension(programWidth, programHeight / 20));
        setMaximumSize(new Dimension(programWidth, programHeight / 20));
        setMinimumSize(new Dimension(programWidth, programHeight / 20));
        setBackground(Color.WHITE);
        setLayout(new FlowLayout(FlowLayout.LEFT, programHgap, 0));

        normal.setImage(normal.getImage().getScaledInstance(programHeight / 20, programHeight / 20, Image.SCALE_SMOOTH));
        pressed.setImage(pressed.getImage().getScaledInstance(programHeight / 20, programHeight / 20, Image.SCALE_SMOOTH));
        loadNormal.setImage(loadNormal.getImage().getScaledInstance(programHeight / 30, programHeight / 30, Image.SCALE_SMOOTH));
        loadPressed.setImage(loadPressed.getImage().getScaledInstance(programHeight / 30, programHeight / 30, Image.SCALE_SMOOTH));

        
        backButton.setPressedIcon(pressed);
        backButton.setPreferredSize(new Dimension(programHeight / 20, programHeight / 20));
        backButton.setMaximumSize(new Dimension(programHeight / 20, programHeight / 20));
        backButton.setMinimumSize(new Dimension(programHeight / 20, programHeight / 20));
        backButton.setOpaque(false);
        backButton.setBorder(BorderFactory.createEmptyBorder());
        backButton.setContentAreaFilled(false);
        backButton.setFocusPainted(false);

        titleLabel.setText(title);
        titleLabel.setPreferredSize(new Dimension(programWidth - 2 * (programHeight / 20 + programHgap * 2), programHeight / 20));
        titleLabel.setMaximumSize(new Dimension(programWidth - 2 * (programHeight / 20 + programHgap * 2), programHeight / 20));
        titleLabel.setMinimumSize(new Dimension(programWidth - 2 * (programHeight / 20 + programHgap * 2), programHeight / 20));
        titleLabel.setFont(new Font("맑은 고딕", Font.BOLD, 22));
        titleLabel.setHorizontalAlignment(JLabel.CENTER);

        
        loadButton.setPressedIcon(loadPressed);
        loadButton.setPreferredSize(new Dimension(programHeight / 20, programHeight / 20));
        loadButton.setMaximumSize(new Dimension(programHeight / 20, programHeight / 20));
        loadButton.setMinimumSize(new Dimension(programHeight / 20, programHeight / 20));
        loadButton.setOpaque(false);
        loadButton.setBorder(BorderFactory.createEmptyBorder());
        loadButton.setContentAreaFilled(false);
        loadButton.setFocusPainted(false);
        
        

        add(backButton);
        add(titleLabel);
        add(loadButton);
    }
}