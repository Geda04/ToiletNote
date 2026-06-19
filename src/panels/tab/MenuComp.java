package panels.tab;

import java.awt.*;
import javax.swing.*;
import panels.suportcomp.Line;
import static mainProgram.ToiletNote.programHeight;
import static mainProgram.ToiletNote.programWidth;
import events.ToToiletRecordEdit;
import events.ToGroupRecordEdit;
import events.ToShare;


public class MenuComp extends JPanel {
    public MenuComp() {
        setBackground(Color.WHITE);
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        add(new NewToiletComp());
        add(new Line(1));
        add(new GroupEditComp());
        add(new Line(1));
        add(new ShareComp());
    }

    class NewToiletComp extends JPanel {
        private ImageIcon icon = new ImageIcon("Java/lecture/src/images/menuImg/icon_new_record.png");
        private JLabel iconLabel = new JLabel(icon);
        private JLabel nameLabel = new JLabel("화장실 편집");
        private JLabel explainLabel = new JLabel("새 화장실 정보를 기록하거나 삭제합니다");
        public NewToiletComp() {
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

            
            nameLabel.setPreferredSize(new Dimension(programWidth / 2, programHeight / 20));
            nameLabel.setMaximumSize(new Dimension(programWidth / 2, programHeight / 20));
            nameLabel.setMinimumSize(new Dimension(programWidth / 2, programHeight / 20));
            nameLabel.setFont(new Font("맑은 고딕", Font.BOLD, 24));
            nameLabel.setAlignmentX(JLabel.LEFT_ALIGNMENT);
            nameLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
            nameLabel.setAlignmentY(JLabel.BOTTOM_ALIGNMENT);
            nameLabel.setAlignmentY(Component.BOTTOM_ALIGNMENT);
            nameLabel.setForeground(Color.BLACK);

            
            explainLabel.setPreferredSize(new Dimension(programWidth / 2, programHeight / 20));
            explainLabel.setMaximumSize(new Dimension(programWidth / 2, programHeight / 20));
            explainLabel.setMinimumSize(new Dimension(programWidth / 2, programHeight / 20));
            explainLabel.setFont(new Font("맑은 고딕", Font.PLAIN, 16));
            explainLabel.setAlignmentX(JLabel.LEFT_ALIGNMENT);
            explainLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
            explainLabel.setAlignmentY(JLabel.TOP_ALIGNMENT);
            explainLabel.setAlignmentY(Component.TOP_ALIGNMENT);
            explainLabel.setForeground(Color.GRAY);

            gbc.anchor = GridBagConstraints.WEST;
            gbc.fill = GridBagConstraints.BOTH;
            gbc.gridx = 0;
            gbc.gridy = 0;
            gbc.gridheight = 2;
            add(iconLabel, gbc);

            gbc.gridx = 1;
            gbc.gridy = 0;
            gbc.gridheight = 1;
            gbc.weightx = 1.0;
            add(nameLabel, gbc);

            gbc.gridx = 1;
            gbc.gridy = 1;
            add(explainLabel, gbc);

            addMouseListener(new ToToiletRecordEdit());
            for (Component comp : getComponents()) {
                comp.addMouseListener(new ToToiletRecordEdit());
            }
        }
    }










    class GroupEditComp extends JPanel {
        private ImageIcon icon = new ImageIcon("Java/lecture/src/images/menuImg/icon_group_edit.png");
        private JLabel iconLabel = new JLabel(icon);
        private JLabel nameLabel = new JLabel("그룹 편집");
        private JLabel explainLabel = new JLabel("새 그룹을 만들거나 편집합니다");
        public GroupEditComp() {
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


            nameLabel.setPreferredSize(new Dimension(programWidth / 2, programHeight / 20));
            nameLabel.setMaximumSize(new Dimension(programWidth / 2, programHeight / 20));
            nameLabel.setMinimumSize(new Dimension(programWidth / 2, programHeight / 20));
            nameLabel.setFont(new Font("맑은 고딕", Font.BOLD, 24));
            nameLabel.setAlignmentX(JLabel.LEFT_ALIGNMENT);
            nameLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
            nameLabel.setForeground(Color.BLACK);

            explainLabel.setPreferredSize(new Dimension(programWidth / 2, programHeight / 20));
            explainLabel.setMaximumSize(new Dimension(programWidth / 2, programHeight / 20));
            explainLabel.setMinimumSize(new Dimension(programWidth / 2, programHeight / 20));
            explainLabel.setFont(new Font("맑은 고딕", Font.PLAIN, 16));
            explainLabel.setAlignmentX(JLabel.LEFT_ALIGNMENT);
            explainLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
            explainLabel.setForeground(Color.GRAY);

            gbc.anchor = GridBagConstraints.WEST;
            gbc.fill = GridBagConstraints.HORIZONTAL;
            gbc.gridx = 0;
            gbc.gridy = 0;
            gbc.gridheight = 2; 
            add(iconLabel, gbc);

            gbc.gridx = 1;
            gbc.gridy = 0;
            gbc.gridheight = 1;
            gbc.weightx = 1.0;
            add(nameLabel, gbc);

            gbc.gridx = 1;
            gbc.gridy = 1;
            add(explainLabel, gbc);

            addMouseListener(new ToGroupRecordEdit());
            for (Component comp : getComponents()) {
                comp.addMouseListener(new ToGroupRecordEdit());
            }
        }
    }










    class ShareComp extends JPanel {
        private ImageIcon icon = new ImageIcon("Java/lecture/src/images/menuImg/icon_share.png");
        private JLabel iconLabel = new JLabel(icon);
        private JLabel nameLabel = new JLabel("공유 및 불러오기");
        private JLabel explainLabel = new JLabel("그룹 및 화장실 정보를 파일로 불러옵니다");
        public ShareComp() {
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

            nameLabel.setPreferredSize(new Dimension(programWidth / 2, programHeight / 20));
            nameLabel.setMaximumSize(new Dimension(programWidth / 2, programHeight / 20));
            nameLabel.setMinimumSize(new Dimension(programWidth / 2, programHeight / 20));
            nameLabel.setFont(new Font("맑은 고딕", Font.BOLD, 24));
            nameLabel.setAlignmentX(JLabel.LEFT_ALIGNMENT);
            nameLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
            nameLabel.setForeground(Color.BLACK);

            explainLabel.setPreferredSize(new Dimension(programWidth / 2, programHeight / 20));
            explainLabel.setMaximumSize(new Dimension(programWidth / 2, programHeight / 20));
            explainLabel.setMinimumSize(new Dimension(programWidth / 2, programHeight / 20));
            explainLabel.setFont(new Font("맑은 고딕", Font.PLAIN, 16));
            explainLabel.setAlignmentX(JLabel.LEFT_ALIGNMENT);
            explainLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
            explainLabel.setForeground(Color.GRAY);

            gbc.anchor = GridBagConstraints.WEST;
            gbc.fill = GridBagConstraints.HORIZONTAL;
            gbc.gridx = 0;
            gbc.gridy = 0;
            gbc.gridheight = 2; 
            add(iconLabel, gbc);

            gbc.gridx = 1;
            gbc.gridy = 0;
            gbc.gridheight = 1;
            gbc.weightx = 1.0;
            add(nameLabel, gbc);

            gbc.gridx = 1;
            gbc.gridy = 1;
            add(explainLabel, gbc);

            addMouseListener(new ToShare());
            for (Component comp : getComponents()) {
                comp.addMouseListener(new ToShare());
            }
        }
    }
}
