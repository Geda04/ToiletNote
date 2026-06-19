package panels.tab;

import java.awt.*;

import javax.swing.*;

import static mainProgram.ToiletNote.programHeight;
import static mainProgram.ToiletNote.programWidth;

public class InforComp extends JPanel {
    private ImageIcon icon = new ImageIcon("Java/lecture/src/images/menuImg/icon_toiletnote.png");
    private JLabel iconLabel = new JLabel(icon);
    private JLabel programNameLabel = new JLabel("ToiletNote");
    private JLabel explainLabel = new JLabel("내 화장실 정보 관리 프로그램");
    private JLabel versionLabel = new JLabel("Version 1.0");
    private int fontHeightName;
    private int fontHeightExplain;
    private int fontHeightVersion;
    public InforComp() {
        setPreferredSize(new Dimension(programWidth, programHeight / 10));
        setMaximumSize(new Dimension(programWidth, programHeight / 10));
        setMinimumSize(new Dimension(programWidth, programHeight / 10));
        setBackground(Color.WHITE);
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        icon.setImage(icon.getImage().getScaledInstance(programHeight / 15, programHeight / 15, Image.SCALE_SMOOTH));
        iconLabel.setPreferredSize(new Dimension(programHeight / 10, programHeight / 10));
        iconLabel.setMaximumSize(new Dimension(programHeight / 10, programHeight / 10));
        iconLabel.setMinimumSize(new Dimension(programHeight / 10, programHeight / 10));

        
        programNameLabel.setFont(new Font("맑은 고딕", Font.BOLD, 24));
        FontMetrics fm = programNameLabel.getFontMetrics(programNameLabel.getFont());
        fontHeightName = fm.getHeight();
        programNameLabel.setPreferredSize(new Dimension(programWidth / 2, fontHeightName));
        programNameLabel.setMaximumSize(new Dimension(programWidth / 2, fontHeightName));
        programNameLabel.setMinimumSize(new Dimension(programWidth / 2, fontHeightName));
        programNameLabel.setAlignmentX(JLabel.LEFT_ALIGNMENT);
        programNameLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        programNameLabel.setForeground(Color.BLACK);

        
        explainLabel.setFont(new Font("맑은 고딕", Font.PLAIN, 16));
        fm = explainLabel.getFontMetrics(explainLabel.getFont());
        fontHeightExplain = fm.getHeight();
        explainLabel.setPreferredSize(new Dimension(programWidth / 2, fontHeightExplain));
        explainLabel.setMaximumSize(new Dimension(programWidth / 2, fontHeightExplain));
        explainLabel.setMinimumSize(new Dimension(programWidth / 2, fontHeightExplain));
        explainLabel.setAlignmentX(JLabel.LEFT_ALIGNMENT);
        explainLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        explainLabel.setForeground(Color.GRAY);

        
        versionLabel.setFont(new Font("맑은 고딕", Font.PLAIN, 10));
        fm = versionLabel.getFontMetrics(versionLabel.getFont());
        fontHeightVersion = fm.getHeight();
        versionLabel.setPreferredSize(new Dimension(programWidth / 2, fontHeightVersion));
        versionLabel.setMaximumSize(new Dimension(programWidth / 2, fontHeightVersion));
        versionLabel.setMinimumSize(new Dimension(programWidth / 2, fontHeightVersion));
        versionLabel.setAlignmentX(JLabel.LEFT_ALIGNMENT);
        versionLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        versionLabel.setForeground(new Color(52, 120, 246));

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridheight = 3;
        add(iconLabel, gbc);

        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.weightx = 1.0;
        gbc.gridheight = 1;
        add(programNameLabel, gbc);

        gbc.gridy = 1;
        add(versionLabel, gbc);

        gbc.fill = GridBagConstraints.BOTH;
        gbc.gridy = 2;
        add(explainLabel, gbc);
    }
}
