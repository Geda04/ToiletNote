package panels.suportcomp;

import java.awt.*;
import javax.swing.*;
import toilet.Toilet;

import static mainProgram.ToiletNote.programHeight;
import static mainProgram.ToiletNote.programWidth;

public class ToiletComp extends JPanel {
    private Toilet toilet;
    private JLabel toiletName = new JLabel();
    private JLabel toiletLocation = new JLabel();
    private JLabel toiletNotes = new JLabel();
    private JButton toiletOCLabel = new JButton();
    private ImageIcon openIcon = new ImageIcon("Java/lecture/src/images/mainImg/oc_open.png");
    private ImageIcon closedIcon = new ImageIcon("Java/lecture/src/images/mainImg/oc_closed.png");
    private int width = programWidth;
    private int height = programHeight / 10;

    public ToiletComp(Toilet t, Color color) {
        toilet = t;
        setPreferredSize(new Dimension(width, height));
        setMaximumSize(new Dimension(width, height));
        setMinimumSize(new Dimension(width, height));
        setBackground(color);
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        openIcon.setImage(openIcon.getImage().getScaledInstance(height, height / 3, Image.SCALE_SMOOTH));
        closedIcon.setImage(closedIcon.getImage().getScaledInstance(height, height / 3, Image.SCALE_SMOOTH));

        //comp settings
        toiletName.setText(t.getName());
        toiletName.setPreferredSize(new Dimension(width - height, height / 3));
        toiletName.setMaximumSize(new Dimension(width - height, height/3));
        toiletName.setMinimumSize(new Dimension(width - height, height/3));
        toiletName.setAlignmentX(JLabel.LEFT_ALIGNMENT);
        toiletName.setAlignmentX(Component.LEFT_ALIGNMENT);
        toiletName.setFont(new Font("맑은 고딕", Font.PLAIN, 20));

        toiletLocation.setText(t.getLocation());
        toiletLocation.setPreferredSize(new Dimension(width - height, height / 3));
        toiletLocation.setMaximumSize(new Dimension(width - height, height/3));
        toiletLocation.setMinimumSize(new Dimension(width - height, height/3));
        toiletLocation.setAlignmentX(JLabel.LEFT_ALIGNMENT);
        toiletLocation.setAlignmentX(Component.LEFT_ALIGNMENT);
        toiletLocation.setFont(new Font("맑은 고딕", Font.PLAIN, 16));

        toiletNotes.setText(t.getNotes());
        toiletNotes.setPreferredSize(new Dimension(width - height, height / 3));
        toiletNotes.setMaximumSize(new Dimension(width - height, height/3));
        toiletNotes.setMinimumSize(new Dimension(width - height, height/3));
        toiletNotes.setAlignmentX(JLabel.LEFT_ALIGNMENT);
        toiletNotes.setAlignmentX(Component.LEFT_ALIGNMENT);
        toiletNotes.setFont(new Font("맑은 고딕", Font.PLAIN, 16));

        toiletOCLabel.setPreferredSize(new Dimension(height, height / 3));
        toiletOCLabel.setMaximumSize(new Dimension(height, height / 3));
        toiletOCLabel.setMinimumSize(new Dimension(height, height / 3));
        toiletOCLabel.setOpaque(false);
        toiletOCLabel.setBorderPainted(false);
        toiletOCLabel.setContentAreaFilled(false);
        toiletOCLabel.setFocusPainted(false);
        toiletOCLabel.setIcon(closedIcon);
        

        //information comp settings
        gbc.gridx = 0;
        gbc.weightx = 1.0;

        gbc.gridy = 0;
        add(toiletName, gbc);
        gbc.gridy = 1;
        add(toiletLocation, gbc);
        gbc.gridy = 2;
        add(toiletNotes, gbc);

        //OClabel
        gbc.gridx = 1;
        gbc.gridy = 1;
        add(toiletOCLabel, gbc);
    }
    public Toilet getToilet() {
        return toilet;
    }
    public void setOpen() {
        toiletOCLabel.setIcon(openIcon);
    }
    public void setClosed() {
        toiletOCLabel.setIcon(closedIcon);
    }
    public void unvisible() {
        setVisible(false);
    }
    public void visible() {
        setVisible(true);
    }
}
