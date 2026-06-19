package panels.menu.groupRecordEdit;

import java.awt.*;
import javax.swing.*;

import java.util.HashSet;
import java.util.Set;
import java.util.List;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.ItemEvent;

import panels.menu.TopComp;
import panels.suportcomp.Line;
import toilet.Toilet;
import toilet.ToiletGroup;
import utils.Updater;
import files.AppData;

import static mainProgram.ToiletNote.colorTemplate;
import static mainProgram.ToiletNote.programHeight;
import static mainProgram.ToiletNote.programWidth;
import static mainProgram.ToiletNote.programHgap;









public class GroupRecordEditComp extends JPanel {
    private TextFieldComp nameComp = new TextFieldComp("이름", "예) 출근길 화장실");
    private ToiletList toiletList = new ToiletList();
    private SummitComp summit = new SummitComp();
    public GroupRecordEditComp(String name, GroupRecordEditPanel parent) {
        TopComp backComp = new TopComp("그룹 편집");
        ToiletGroup group = AppData.getInstance().getGroup(name);
        ToiletListHeaderComp toiletListHeaderComp = new ToiletListHeaderComp("그룹에 포함된 화장실 숨기기");
        setPreferredSize(new Dimension(programWidth, programHeight));
        setMaximumSize(new Dimension(programWidth, programHeight));
        setMinimumSize(new Dimension(programWidth, programHeight));
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBackground(Color.WHITE);
        nameComp.textField.setText(group.getGroupName());
        nameComp.textField.setForeground(Color.BLACK);
        toiletList.setChecks(group.getToiletIds());
        add(backComp);
        add(new Line(1));
        add(nameComp);
        add(toiletListHeaderComp);
        add(toiletList);
        add(summit);

        //backButton event
        backComp.getComponent(0).addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                ToiletCheckComp.resetIds();
                parent.fromEditToGroupListPanel();
            }
            //go to toiletRecordEditPanel event needed
        });
        //summitButton event
        summit.getComponent(0).addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (isNameEmpty(nameComp)){
                    summit.getError();
                    return;
                }
                group.setGroupName(nameComp.getText());
                group.setToiletIds(toiletList.getIds());
                ToiletCheckComp.resetIds();
                parent.fromEditToGroupListPanel();
                Updater.update();
                //go to toiletRecordEditPanel event needed
            }
        });
        ((JCheckBox)toiletListHeaderComp.getComponent(2)).addItemListener(e -> {
            if(e.getStateChange() == ItemEvent.SELECTED) {
                toiletList.setHideIncludedInGroup(group.getToiletIds());
            }
            else
                toiletList.setVisibleAll();
        });
    }
    public GroupRecordEditComp(GroupRecordEditPanel parent) {
        Updater.add(this);
        TopComp backComp = new TopComp("새 그룹 생성");
        ToiletListHeaderComp toiletListHeaderComp = new ToiletListHeaderComp("다른 그룹에 포함된 화장실 숨기기");
        setPreferredSize(new Dimension(programWidth, programHeight));
        setMaximumSize(new Dimension(programWidth, programHeight));
        setMinimumSize(new Dimension(programWidth, programHeight));
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBackground(Color.WHITE);
        add(backComp);
        add(new Line(1));
        add(nameComp);
        add(toiletListHeaderComp);
        add(toiletList);
        add(summit);

        //backButton event
        backComp.getComponent(0).addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                ToiletCheckComp.resetIds();
                toiletList.updateList();
                nameComp.clearText();
                parent.ToGroupListPanel();
                toiletListHeaderComp.resetCheck();
            }
        });
        //summitButton event
        summit.getComponent(0).addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (isNameEmpty(nameComp)){
                    summit.getError();
                    return;
                }
                AppData.getInstance().pushGroup(new ToiletGroup(nameComp.getText(), toiletList.getIds()));
                ToiletCheckComp.resetIds();
                toiletList.updateList();
                nameComp.clearText();
                Updater.update();
                parent.ToGroupListPanel();
            }
        });
        ((JCheckBox)toiletListHeaderComp.getComponent(2)).addItemListener(e -> {
            if(e.getStateChange() == ItemEvent.SELECTED) {
                toiletList.setHideIncludedInGroups();
            }
            else
                toiletList.setVisibleAll();
        });
    }
    public void update() {
        toiletList.updateList();
    }
    public boolean isNameEmpty(TextFieldComp nameComp) {
        if (nameComp.getText().equals(nameComp.getExplain())) {
            return true;
        }
        return false;
    }
}











class TextFieldComp extends JPanel {
    JTextField textField = new JTextField();
    private String explain;
    private JLabel nameLabel = new JLabel();
    
    public TextFieldComp(String name, String explain) {
        this.explain = explain;
        setPreferredSize(new Dimension(programWidth, programHeight / 10));
        setMaximumSize(new Dimension(programWidth, programHeight / 10));
        setMinimumSize(new Dimension(programWidth, programHeight / 10));
        setBackground(Color.WHITE);
        setLayout(new FlowLayout(FlowLayout.LEFT, programHgap, 0));

        nameLabel.setText(name);
        nameLabel.setPreferredSize(new Dimension(programWidth - 2 * programHgap, programHeight / 20));
        nameLabel.setMaximumSize(new Dimension(programWidth - 2 * programHgap, programHeight / 20));
        nameLabel.setMinimumSize(new Dimension(programWidth - 2 * programHgap, programHeight / 20));
        nameLabel.setFont(new Font("맑은 고딕", Font.BOLD, 20));
        nameLabel.setHorizontalAlignment(JLabel.LEFT);
        nameLabel.setForeground(Color.GRAY);
        nameLabel.setVerticalAlignment(JLabel.BOTTOM);

        textField.setText(explain);
        textField.setPreferredSize(new Dimension(programWidth - 2 * programHgap, programHeight / 20));
        textField.setMaximumSize(new Dimension(programWidth - 2 * programHgap, programHeight / 20));
        textField.setMinimumSize(new Dimension(programWidth - 2 * programHgap, programHeight / 20));
        textField.setFont(new Font("맑은 고딕", Font.PLAIN, 20));
        textField.setBackground(Color.WHITE);
        textField.setForeground(Color.LIGHT_GRAY);

        add(nameLabel);
        add(textField);
        textField.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (textField.getText().equals(explain)) {
                    textField.setText("");
                    textField.setForeground(Color.BLACK);
                }
            }
            @Override
            public void focusLost(FocusEvent e) {
                if (textField.getText().length() == 0) {
                    textField.setText(explain);
                    textField.setForeground(Color.LIGHT_GRAY);
                }
            }
        });
    }
    public void clearText() {
        textField.setText(explain);
        textField.setForeground(Color.LIGHT_GRAY);
    }
    public String getText() {
        return textField.getText();
    }
    public String getExplain() {
        return explain;
    }
}









class ToiletListHeaderComp extends JPanel {
    private ImageIcon normal = new ImageIcon("Java/lecture/src/images/recordImg/switch_off.png");
    private ImageIcon checked = new ImageIcon("Java/lecture/src/images/recordImg/switch_on.png");
    private JLabel nameLabel = new JLabel("화장실 목록");
    private JLabel explainCheck = new JLabel();
    private JCheckBox removeIncludedCheck = new JCheckBox(normal);
    public ToiletListHeaderComp(String explain) {
        //image resize
        normal.setImage(normal.getImage().getScaledInstance(programHeight / 20, programHeight / 40, Image.SCALE_SMOOTH));
        checked.setImage(checked.getImage().getScaledInstance(programHeight / 20, programHeight / 40, Image.SCALE_SMOOTH));

        setPreferredSize(new Dimension(programWidth, programHeight / 20));
        setMaximumSize(new Dimension(programWidth, programHeight / 20));
        setMinimumSize(new Dimension(programWidth, programHeight / 20));
        setBackground(Color.WHITE);
        setLayout(new FlowLayout(FlowLayout.LEFT, programHgap, 0));

        
        nameLabel.setPreferredSize(new Dimension((programWidth - 4 * programHgap - programHeight / 20) / 2, programHeight / 20));
        nameLabel.setMaximumSize(new Dimension((programWidth - 4 * programHgap - programHeight / 20) / 2, programHeight / 20));
        nameLabel.setMinimumSize(new Dimension((programWidth - 4 * programHgap - programHeight / 20) / 2, programHeight / 20));
        nameLabel.setFont(new Font("맑은 고딕", Font.BOLD, 16));
        nameLabel.setHorizontalAlignment(JLabel.LEFT);
        nameLabel.setForeground(Color.GRAY);

        explainCheck.setText(explain);
        explainCheck.setPreferredSize(new Dimension((programWidth - 4 * programHgap - programHeight / 20) / 2, programHeight / 20));
        explainCheck.setMaximumSize(new Dimension((programWidth - 4 * programHgap - programHeight / 20) / 2, programHeight / 20));
        explainCheck.setMinimumSize(new Dimension((programWidth - 4 * programHgap - programHeight / 20) / 2, programHeight / 20));
        explainCheck.setFont(new Font("맑은 고딕", Font.PLAIN, 12));
        explainCheck.setHorizontalAlignment(JLabel.RIGHT);
        explainCheck.setForeground(colorTemplate[0]);


        
        removeIncludedCheck.setSelectedIcon(checked);
        removeIncludedCheck.setPreferredSize(new Dimension(programHeight / 20, programHeight / 40));
        removeIncludedCheck.setMaximumSize(new Dimension(programHeight / 20, programHeight / 40));
        removeIncludedCheck.setMinimumSize(new Dimension(programHeight / 20, programHeight / 40));
        removeIncludedCheck.setVerticalAlignment(JButton.BOTTOM);
        removeIncludedCheck.setOpaque(false);
        removeIncludedCheck.setBorder(BorderFactory.createEmptyBorder());
        removeIncludedCheck.setContentAreaFilled(false);
        removeIncludedCheck.setFocusPainted(false);

        add(nameLabel);
        add(explainCheck);
        add(removeIncludedCheck);
    }
    public void resetCheck() {
        removeIncludedCheck.setSelected(false);
    }
}







class ToiletList extends JScrollPane {
    private JPanel panel = new JPanel();
    public ToiletList() {
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Color.WHITE);
        setBackground(Color.WHITE);
        getVerticalScrollBar().setUnitIncrement(30);
        setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);
        setBorder(BorderFactory.createEmptyBorder());
        getViewport().setView(panel);
        for (Toilet toilet : AppData.getInstance().getToilets()) {
            panel.add(new ToiletCheckComp(toilet, this));
        }
    }
    public void setHideIncludedInGroup(List<Integer> idList) {
        for (Component comp : panel.getComponents()) {
            if (include(((ToiletCheckComp)comp).getId(), idList)) {
                comp.setVisible(false);
            }
        }
    }
    public void setHideIncludedInGroups() {
        Set<Integer> idList = new HashSet<Integer>();
        for (ToiletGroup group : AppData.getInstance().getGroups()) {
            idList.addAll(group.getToiletIds());
        }
        for (Component comp : panel.getComponents()) {
            if (include(((ToiletCheckComp)comp).getId(), idList)) {
                comp.setVisible(false);
            }
        }
    }
    public void setVisibleAll() {
        for (Component comp : panel.getComponents()) {
            if (comp.isVisible() == false) {
                comp.setVisible(true);
            }
        }
    }
    public JPanel getPanel() { return panel; }
    public void updateList() {
        panel.removeAll();
        for (Toilet toilet : AppData.getInstance().getToilets()) {
            panel.add(new ToiletCheckComp(toilet, this));
        }
        revalidate();
        repaint();
    }
    public List<Integer> getIds() {
        return ToiletCheckComp.getIds();
    }
    public void setChecks(List<Integer> idList) {
        for (Component c : panel.getComponents()) {
            if (c instanceof ToiletCheckComp) {
                if (include(((ToiletCheckComp)c).getId(), idList))
                    ((ToiletCheckComp)c).check();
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
    private boolean include(int id, Set<Integer> list) {
        for (int i : list) {
            if (i == id)
                return true;
        }
        return false;
    }
}










class SummitComp extends JPanel {
    ImageIcon normal = new ImageIcon("Java/lecture/src/images/recordImg/summit_normal.png");
    ImageIcon pressed = new ImageIcon("Java/lecture/src/images/recordImg/summit_hover.png");
    ImageIcon errorNormal = new ImageIcon("Java/lecture/src/images/recordImg/group_error_normal.png");
    ImageIcon errorPressed = new ImageIcon("Java/lecture/src/images/recordImg/group_error_pressed.png");
    private JButton summitButton = new JButton(normal);
    public SummitComp() {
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