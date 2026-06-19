package panels.menu.share;

import java.awt.*;
import javax.swing.*;
import java.util.List;
import java.awt.event.ItemEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import panels.suportcomp.Line;
import events.ToTab;
import toilet.Toilet;
import toilet.ToiletGroup;
import files.AppData;
import files.FileManager;
import utils.Updater;

import static mainProgram.ToiletNote.programHeight;
import static mainProgram.ToiletNote.programWidth;
import static mainProgram.ToiletNote.programHgap;
import static mainProgram.ToiletNote.colorTemplate;


public class ShareMenuPanel extends JPanel {
    private ShareTopComp topComp = new ShareTopComp("공유 및 불러오기");
    private ShareListHeaderComp headerComp = new ShareListHeaderComp();
    private ToiletGroupList list = new ToiletGroupList();
    private ShareSummitComp summitComp = new ShareSummitComp();
    public ShareMenuPanel() {
        Updater.add(this);
        setBackground(Color.WHITE);
        setPreferredSize(new Dimension(programWidth, programHeight));
        setMaximumSize(new Dimension(programWidth, programHeight));
        setMinimumSize(new Dimension(programWidth, programHeight));
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        add(topComp);
        add(new Line(1));
        add(headerComp);
        add(list);
        add(summitComp);



        ((JButton)topComp.getComponent(0)).addMouseListener(new ToTab());
        ((JButton)topComp.getComponent(0)).addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                ToiletShareCheckComp.resetIds();
                GroupShareCheckComp.resetNames();
                headerComp.getCheckBox().setSelected(false);
            }
        });
        ((JButton)topComp.getComponent(2)).addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                FileManager.getShareData();
            }
        });
        ((JButton)summitComp.getComponent(0)).addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                List<Integer> idList = list.getIds();
                List<String> nameList = list.getNames();
                if (idList.size() == 0 && nameList.size() == 0) {
                    summitComp.getError();
                    return;
                }
                FileManager.doShareData(idList, nameList);
            }
        });
        headerComp.getCheckBox().addItemListener(e -> {
            if (e.getStateChange() == ItemEvent.SELECTED) {
                list.setHideToilets();
                headerComp.setText("그룹 목록");
            }
            else {
                list.setHideGroups();
                headerComp.setText("화장실 목록");
            }
        });
    }
    public void update() {
        list.updateList();
    }
}












class ShareListHeaderComp extends JPanel {
    private ImageIcon normal = new ImageIcon("Java/lecture/src/images/recordImg/switch_off.png");
    private ImageIcon checked = new ImageIcon("Java/lecture/src/images/recordImg/switch_on.png");
    private JLabel nameLabel = new JLabel("화장실 목록");
    private JCheckBox toggle = new JCheckBox(normal);
    private JLabel explainCheck = new JLabel("화장실 그룹 토글");
    public ShareListHeaderComp() {
        //image resize
        normal.setImage(normal.getImage().getScaledInstance(programHeight / 20, programHeight / 40, Image.SCALE_SMOOTH));
        checked.setImage(checked.getImage().getScaledInstance(programHeight / 20, programHeight / 40, Image.SCALE_SMOOTH));

        setPreferredSize(new Dimension(programWidth, programHeight / 20));
        setMaximumSize(new Dimension(programWidth, programHeight / 20));
        setMinimumSize(new Dimension(programWidth, programHeight / 20));
        setBackground(Color.WHITE);
        setLayout(new FlowLayout(FlowLayout.LEFT, programHgap, 0));

        //name label settings
        nameLabel.setPreferredSize(new Dimension((programWidth - 4 * programHgap - programHeight / 20) / 2, programHeight / 20));
        nameLabel.setMaximumSize(new Dimension((programWidth - 4 * programHgap - programHeight / 20) / 2, programHeight / 20));
        nameLabel.setMinimumSize(new Dimension((programWidth - 4 * programHgap - programHeight / 20) / 2, programHeight / 20));
        nameLabel.setFont(new Font("맑은 고딕", Font.BOLD, 16));
        nameLabel.setHorizontalAlignment(JLabel.LEFT);
        nameLabel.setForeground(Color.GRAY);

        explainCheck.setPreferredSize(new Dimension((programWidth - 4 * programHgap - programHeight / 20) / 2, programHeight / 20));
        explainCheck.setMaximumSize(new Dimension((programWidth - 4 * programHgap - programHeight / 20) / 2, programHeight / 20));
        explainCheck.setMinimumSize(new Dimension((programWidth - 4 * programHgap - programHeight / 20) / 2, programHeight / 20));
        explainCheck.setFont(new Font("맑은 고딕", Font.PLAIN, 12));
        explainCheck.setHorizontalAlignment(JLabel.RIGHT);
        explainCheck.setForeground(colorTemplate[0]);


        toggle.setSelectedIcon(checked);
        toggle.setPreferredSize(new Dimension(programHeight / 20, programHeight / 40));
        toggle.setMaximumSize(new Dimension(programHeight / 20, programHeight / 40));
        toggle.setMinimumSize(new Dimension(programHeight / 20, programHeight / 40));
        toggle.setVerticalAlignment(JButton.BOTTOM);
        toggle.setOpaque(false);
        toggle.setBorder(BorderFactory.createEmptyBorder());
        toggle.setContentAreaFilled(false);
        toggle.setFocusPainted(false);
        toggle.setSelected(false);

        add(nameLabel);
        add(explainCheck);
        add(toggle);
    }
    public JCheckBox getCheckBox() {
        return toggle;
    }
    public void setText(String name) {
        nameLabel.setText(name);
    }
}













class ToiletGroupList extends JScrollPane {
    private JPanel panel = new JPanel();
    public ToiletGroupList() {
        setPreferredSize(new Dimension(programWidth, programHeight - 3 * programHeight / 20 - 1));
        setMaximumSize(new Dimension(programWidth, programHeight - 3 * programHeight / 20 - 1));
        setMinimumSize(new Dimension(programWidth, programHeight - 3 * programHeight / 20 - 1));
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Color.WHITE);
        setBackground(Color.WHITE);
        getVerticalScrollBar().setUnitIncrement(30);
        setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);
        setBorder(BorderFactory.createEmptyBorder());
        getViewport().setView(panel);
        int counter = 0;
        for (Toilet toilet : AppData.getInstance().getToilets()) {
            panel.add(new ToiletShareCheckComp(toilet, this, ++counter % 2 == 0? colorTemplate[1] : Color.WHITE));
        }
        for (ToiletGroup group : AppData.getInstance().getGroups()) {
            panel.add(new GroupShareCheckComp(group, this, ++counter % 2 == 0? colorTemplate[1] : Color.WHITE));
        }

        setHideGroups();
    }
    public void setHideGroups() {
        for (Component comp : panel.getComponents()) {
            if (comp instanceof GroupShareCheckComp) {
                comp.setVisible(false);
            }
            if (comp instanceof ToiletShareCheckComp) {
                comp.setVisible(true);
            }
        }
    }
    public void setHideToilets() {
        for (Component comp : panel.getComponents()) {
            if (comp instanceof ToiletShareCheckComp) {
                comp.setVisible(false);
            }
            if (comp instanceof GroupShareCheckComp) {
                comp.setVisible(true);
            }
        }
    }
    public JPanel getPanel() { return panel; }
    public void updateList() {
        int counter = 0;
        panel.removeAll();
        for (Toilet toilet : AppData.getInstance().getToilets()) {
            panel.add(new ToiletShareCheckComp(toilet, this, ++counter % 2 == 0? colorTemplate[1] : Color.WHITE));
        }
        for (ToiletGroup group : AppData.getInstance().getGroups()) {
            panel.add(new GroupShareCheckComp(group, this, ++counter % 2 == 0? colorTemplate[1] : Color.WHITE));
        }
        setHideGroups();
        GroupShareCheckComp.resetNames();
        ToiletShareCheckComp.resetIds();
        revalidate();
        repaint();
    }
    public List<Integer> getIds() {
        return ToiletShareCheckComp.getIds();
    }
    public List<String> getNames() {
        return GroupShareCheckComp.getNames();
    }
    public void setChecks(List<Integer> idList) {
        for (Component c : panel.getComponents()) {
            if (c instanceof ToiletShareCheckComp) {
                if (include(((ToiletShareCheckComp)c).getId(), idList)) {
                    ((ToiletShareCheckComp)c).check();
                    ((ToiletShareCheckComp)c).uncheckable();
                }
            }
        }
    }
    public void setchackable(List<Integer> idList) {
        for (Component c : panel.getComponents()) {
            if (c instanceof ToiletShareCheckComp) {
                if (include(((ToiletShareCheckComp)c).getId(), idList)) {
                    ((ToiletShareCheckComp)c).checkable();
                }
            }
        }
    }
    private boolean include(int id, List<Integer> list) {
        for (int i : list) {
            if (i == id)
                return true;
        }
        return false;
    }
}









class ShareSummitComp extends JPanel {
    ImageIcon normal = new ImageIcon("Java/lecture/src/images/shareLoadImg/share_summit_normal.png");
    ImageIcon pressed = new ImageIcon("Java/lecture/src/images/shareLoadImg/share_summit_pressed.png");
    ImageIcon errorNormal = new ImageIcon("Java/lecture/src/images/shareLoadImg/share_summit_error_normal.png");
    ImageIcon errorPressed = new ImageIcon("Java/lecture/src/images/shareLoadImg/share_summit_error_pressed.png");
    private JButton summitButton = new JButton(normal);
    public ShareSummitComp() {
        setPreferredSize(new Dimension(programWidth, programHeight / 20));
        setMaximumSize(new Dimension(programWidth, programHeight / 20));
        setMinimumSize(new Dimension(programWidth, programHeight / 20));
        setBackground(Color.WHITE);
        setLayout(new FlowLayout(FlowLayout.LEFT, programHgap, 0));
        summitButton.setPreferredSize(new Dimension(programWidth - 2 * programHgap, programHeight / 20));
        summitButton.setMaximumSize(new Dimension(programWidth - 2 * programHgap, programHeight / 20));
        summitButton.setMinimumSize(new Dimension(programWidth - 2 * programHgap, programHeight / 20));
        summitButton.setPressedIcon(pressed);
        summitButton.setOpaque(false);
        summitButton.setBorder(BorderFactory.createEmptyBorder());
        summitButton.setContentAreaFilled(false);
        summitButton.setFocusPainted(false);
        add(summitButton);
    }
    public void getError() {
        summitButton.setIcon(errorNormal);
        summitButton.setPressedIcon(errorPressed);
        Timer timer = new Timer(1000, e -> {
            summitButton.setIcon(normal);
            summitButton.setPressedIcon(pressed);
        });
        timer.setRepeats(false);
        timer.start();
    }
}