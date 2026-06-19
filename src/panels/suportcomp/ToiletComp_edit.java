package panels.suportcomp;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.*;

import files.AppData;
import toilet.Toilet;
import utils.Updater;

import static mainProgram.ToiletNote.programHeight;
import static mainProgram.ToiletNote.programWidth;

public class ToiletComp_edit extends JPanel {
    private JLabel toiletName = new JLabel();
    private JLabel toiletLocation = new JLabel();
    private JButton toiletEditButton = new JButton();
    private JButton toiletRemoveButton = new JButton();
    private boolean sure = false;
    private ImageIcon toiletEditNormal = new ImageIcon("Java/lecture/src/images/listImg/edit_normal.png");
    private ImageIcon toiletEditpressed = new ImageIcon("Java/lecture/src/images/listImg/edit_pressed.png");
    private ImageIcon toiletSureNormal = new ImageIcon("Java/lecture/src/images/listImg/remove_sure_normal.png");
    private ImageIcon toiletSurepressed = new ImageIcon("Java/lecture/src/images/listImg/remove_sure_pressed.png");
    private ImageIcon toiletRemoveNormal = new ImageIcon("Java/lecture/src/images/listImg/remove_normal.png");
    private ImageIcon toiletRemovepressed = new ImageIcon("Java/lecture/src/images/listImg/remove_pressed.png");
    private int width = programWidth;
    private int height = programHeight / 10;
    private Toilet toilet;

    public ToiletComp_edit(Toilet t, Color color) {
        toilet = t;
        setPreferredSize(new Dimension(width, height));
        setMaximumSize(new Dimension(width, height));
        setMinimumSize(new Dimension(width, height));
        setBackground(color);
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        //img resize
        toiletEditNormal.setImage(toiletEditNormal.getImage().getScaledInstance(height / 2, height / 2, Image.SCALE_SMOOTH));
        toiletEditpressed.setImage(toiletEditpressed.getImage().getScaledInstance(height / 2, height / 2, Image.SCALE_SMOOTH));
        toiletSureNormal.setImage(toiletSureNormal.getImage().getScaledInstance(height / 2, height / 2, Image.SCALE_SMOOTH));
        toiletSurepressed.setImage(toiletSurepressed.getImage().getScaledInstance(height / 2, height / 2, Image.SCALE_SMOOTH));
        toiletRemoveNormal.setImage(toiletRemoveNormal.getImage().getScaledInstance(height / 2, height / 2, Image.SCALE_SMOOTH));
        toiletRemovepressed.setImage(toiletRemovepressed.getImage().getScaledInstance(height / 2, height / 2, Image.SCALE_SMOOTH));

        //comp settings
        toiletName.setText(toilet.getName());
        toiletName.setPreferredSize(new Dimension(width - 2 * height, height / 2));
        toiletName.setMaximumSize(new Dimension(width - 2 * height, height/2));
        toiletName.setMinimumSize(new Dimension(width - 2 * height, height/2));
        toiletName.setAlignmentX(JLabel.LEFT_ALIGNMENT);
        toiletName.setAlignmentX(Component.LEFT_ALIGNMENT);
        toiletName.setFont(new Font("맑은 고딕", Font.PLAIN, 26));

        toiletLocation.setText(toilet.getLocation());
        toiletLocation.setPreferredSize(new Dimension(width - 2 * height, height / 2));
        toiletLocation.setMaximumSize(new Dimension(width - 2 * height, height/2));
        toiletLocation.setMinimumSize(new Dimension(width - 2 * height, height/2));
        toiletLocation.setAlignmentX(JLabel.LEFT_ALIGNMENT);
        toiletLocation.setAlignmentX(Component.LEFT_ALIGNMENT);
        toiletLocation.setFont(new Font("맑은 고딕", Font.PLAIN, 20));

        toiletEditButton.setPreferredSize(new Dimension(height / 2, height / 2));
        toiletEditButton.setMaximumSize(new Dimension(height / 2, height / 2));
        toiletEditButton.setMinimumSize(new Dimension(height / 2, height / 2));
        toiletEditButton.setIcon(toiletEditNormal);
        toiletEditButton.setPressedIcon(toiletEditpressed);
        toiletEditButton.setOpaque(false);
        toiletEditButton.setBorderPainted(false);
        toiletEditButton.setContentAreaFilled(false);
        toiletEditButton.setFocusPainted(false);

        toiletRemoveButton.setPreferredSize(new Dimension(height / 2, height / 2));
        toiletRemoveButton.setMaximumSize(new Dimension(height / 2, height / 2));
        toiletRemoveButton.setMinimumSize(new Dimension(height / 2, height / 2));
        toiletRemoveButton.setIcon(toiletRemoveNormal);
        toiletRemoveButton.setPressedIcon(toiletRemovepressed);
        toiletRemoveButton.setOpaque(false);
        toiletRemoveButton.setBorderPainted(false);
        toiletRemoveButton.setContentAreaFilled(false);
        toiletRemoveButton.setFocusPainted(false);
        toiletRemoveButton.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                isRemoveSure();
            }
        });

        //information comp settings
        gbc.gridx = 0;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.BOTH;

        gbc.gridy = 0;
        add(toiletName, gbc);
        gbc.gridy = 1;
        add(toiletLocation, gbc);

        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.gridheight = 2;
        gbc.fill = GridBagConstraints.NONE;
        add(toiletEditButton, gbc);

        gbc.gridx = 2;
        add(toiletRemoveButton, gbc);
    }
    public Toilet getToilet() {
        return toilet;
    }
    public void isRemoveSure() {
        if (!sure) {
            sure = true;
            toiletRemoveButton.setIcon(toiletSureNormal);
            toiletRemoveButton.setPressedIcon(toiletSurepressed);
            Timer timer = new Timer(1000, e -> {
            toiletRemoveButton.setIcon(toiletRemoveNormal);
            toiletRemoveButton.setPressedIcon(toiletRemovepressed);
            sure = false;
        });
        timer.setRepeats(false);
        timer.start();
        }
        else {
            AppData.getInstance().popToilet(toilet.getId());
            Updater.update();
        }
    }
}
