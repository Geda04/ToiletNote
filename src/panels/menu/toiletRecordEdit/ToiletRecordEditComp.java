package panels.menu.toiletRecordEdit;

import java.awt.*;
import javax.swing.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.time.DayOfWeek;
import java.time.LocalTime;

import panels.menu.TopComp;
import panels.suportcomp.Line;
import toilet.TimeSlot;
import toilet.Toilet;
import utils.Updater;
import files.AppData;

import static panels.suportcomp.SupportMethod.getChoseong;
import static mainProgram.ToiletNote.programHeight;
import static mainProgram.ToiletNote.programWidth;
import static mainProgram.ToiletNote.programHgap;









public class ToiletRecordEditComp extends JPanel {
    private TextFieldComp nameComp = new TextFieldComp("이름", "예) 홍대 화장실");
    private TextFieldComp locationComp = new TextFieldComp("위치", "예) 홍대입구역 1번 출구");
    private TextFieldComp noteComp = new TextFieldComp("메모", "예) 비밀번호 : 1234");
    private OpenTimeHeaderComp openTimeHeaderComp = new OpenTimeHeaderComp();
    private TimeList timeList = new TimeList();
    private SummitComp summit = new SummitComp();
    public ToiletRecordEditComp(int id, ToiletRecordEditPanel parent) {
        TopComp backComp = new TopComp("화장실 편집");
        Toilet toilet = AppData.getInstance().getToilet(id);
        setPreferredSize(new Dimension(programWidth, programHeight));
        setMaximumSize(new Dimension(programWidth, programHeight));
        setMinimumSize(new Dimension(programWidth, programHeight));
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBackground(Color.WHITE);
        nameComp.getTextField().setText(toilet.getName());
        nameComp.getTextField().setForeground(Color.BLACK);
        locationComp.getTextField().setText(toilet.getLocation());
        locationComp.getTextField().setForeground(Color.BLACK);
        if (!toilet.getNotes().equals("ㅤ")) {
            noteComp.getTextField().setText(toilet.getNotes());
            noteComp.getTextField().setForeground(Color.BLACK);
        }
        timeList.setTimes(toilet.getTimeSlots());
        add(backComp);
        add(new Line(1));
        add(nameComp);
        add(locationComp);
        add(noteComp);
        add(openTimeHeaderComp);
        add(timeList);
        add(summit);

        //addbutton event
        openTimeHeaderComp.getComponent(1).addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                timeList.getPanel().add(new OpenTimeComp(timeList));
                timeList.revalidate();
                timeList.repaint();
            }
        });
        //backButton event
        backComp.getComponent(0).addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                OpenTimeComp.resetCount();
                parent.fromEditToToiletListPanel();
            }
            //go to toiletRecordEditPanel event needed
        });
        //summitButton event
        summit.getComponent(0).addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (isThereAnyEmpty(nameComp, locationComp)){
                    summit.getError();
                    return;
                }
                toilet.setName(nameComp.getText());
                toilet.setLocation(locationComp.getText());
                toilet.setChoseong(getChoseong(nameComp.getText()));
                toilet.setNotes("ㅤ");
                toilet.setTimeSlots(timeList.getTimes());
                if (noteComp.isNoteEmpty())
                    toilet.setNotes("ㅤ");
                else 
                    toilet.setNotes(noteComp.getText());
                OpenTimeComp.resetCount();
                parent.fromEditToToiletListPanel();
                Updater.update();
                //go to toiletRecordEditPanel event needed
            }
        });
    }
    public ToiletRecordEditComp(ToiletRecordEditPanel parent) {
        TopComp backComp = new TopComp("새 화장실 기록");
        setPreferredSize(new Dimension(programWidth, programHeight));
        setMaximumSize(new Dimension(programWidth, programHeight));
        setMinimumSize(new Dimension(programWidth, programHeight));
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBackground(Color.WHITE);
        add(backComp);
        add(new Line(1));
        add(nameComp);
        add(locationComp);
        add(noteComp);
        add(openTimeHeaderComp);
        add(timeList);
        add(summit);

        //addbutton event
        openTimeHeaderComp.getComponent(1).addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                timeList.getPanel().add(new OpenTimeComp(timeList));
                timeList.revalidate();
                timeList.repaint();
            }
        });
        //backButton event
        backComp.getComponent(0).addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                OpenTimeComp.resetCount();
                timeList.clearList();
                nameComp.clearText();
                locationComp.clearText();
                noteComp.clearText();
                parent.ToToiletListPanel();
            }
        });
        //summitButton event
        summit.getComponent(0).addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (isThereAnyEmpty(nameComp, locationComp)){
                    summit.getError();
                    return;
                }
                if (noteComp.isNoteEmpty())
                    AppData.getInstance().pushToilet(new Toilet(nameComp.getText(), getChoseong(nameComp.getText()), locationComp.getText(), timeList.getTimes()));
                else 
                    AppData.getInstance().pushToilet(new Toilet(nameComp.getText(), getChoseong(nameComp.getText()), locationComp.getText(), noteComp.getText(), timeList.getTimes()));
                OpenTimeComp.resetCount();
                timeList.clearList();
                nameComp.clearText();
                locationComp.clearText();
                noteComp.clearText();
                Updater.update();
                parent.ToToiletListPanel();
            }
        });
    }
    public boolean isThereAnyEmpty(TextFieldComp nameComp, TextFieldComp locationComp) {
        if (nameComp.getText().equals(nameComp.getExplain()) || locationComp.getText().equals(locationComp.getExplain())) {
            return true;
        }
        return false;
    }
}











class TextFieldComp extends JPanel {
    private JTextField textField = new JTextField();
    private JLabel nameLabel = new JLabel();
    private String explain;
    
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
    public boolean isNoteEmpty() {
        if (textField.getText().equals(explain))
            return true;
        return false;
    }
    public JTextField getTextField() {
        return textField;
    }
}









class OpenTimeHeaderComp extends JPanel {
    private ImageIcon normal = new ImageIcon("Java\\lecture\\src\\images\\recordImg\\add_normal.png");
    private ImageIcon pressed = new ImageIcon("Java\\lecture\\src\\images\\recordImg\\add_hover.png");
    private JLabel nameLabel = new JLabel("개방 시간");
    private JButton addButton = new JButton(normal);
    public OpenTimeHeaderComp() {
        //image resize
        normal.setImage(normal.getImage().getScaledInstance(programHeight / 20, programHeight / 40, Image.SCALE_SMOOTH));
        pressed.setImage(pressed.getImage().getScaledInstance(programHeight / 20, programHeight / 40, Image.SCALE_SMOOTH));

        
        setPreferredSize(new Dimension(programWidth, programHeight / 20));
        setMaximumSize(new Dimension(programWidth, programHeight / 20));
        setMinimumSize(new Dimension(programWidth, programHeight / 20));
        setBackground(Color.WHITE);
        setLayout(new FlowLayout(FlowLayout.LEFT, programHgap, 0));

        
        nameLabel.setPreferredSize(new Dimension(programWidth - 2 * programHgap - programHeight / 10, programHeight / 20));
        nameLabel.setMaximumSize(new Dimension(programWidth - 2 * programHgap - programHeight / 10, programHeight / 20));
        nameLabel.setMinimumSize(new Dimension(programWidth - 2 * programHgap - programHeight / 10, programHeight / 20));
        nameLabel.setFont(new Font("맑은 고딕", Font.BOLD, 16));
        nameLabel.setHorizontalAlignment(JLabel.LEFT);
        nameLabel.setForeground(Color.GRAY);

        
        addButton.setPressedIcon(pressed);
        addButton.setPreferredSize(new Dimension(programHeight / 20, programHeight / 40));
        addButton.setMaximumSize(new Dimension(programHeight / 20, programHeight / 40));
        addButton.setMinimumSize(new Dimension(programHeight / 20, programHeight / 40));
        addButton.setVerticalAlignment(JButton.BOTTOM);
        addButton.setOpaque(false);
        addButton.setBorder(BorderFactory.createEmptyBorder());
        addButton.setContentAreaFilled(false);
        addButton.setFocusPainted(false);

        add(nameLabel);
        add(addButton);
    }
}







class TimeList extends JScrollPane {
    private JPanel panel = new JPanel();
    public TimeList() {
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Color.WHITE);
        setBackground(Color.WHITE);
        getVerticalScrollBar().setUnitIncrement(30);
        setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);
        setBorder(BorderFactory.createEmptyBorder());
        getViewport().setView(panel);
    }
    public JPanel getPanel() { return panel; }
    public void eraseTimeSlot(int id) {
        for (Component c : panel.getComponents()) {
            if (c instanceof OpenTimeComp) {
                if (((OpenTimeComp)c).getId() == id) {
                    panel.remove(c);
                    revalidate();
                    repaint();
                }
            }
        }
    }
    public void clearList() {
        Component[] components = panel.getComponents();
        for (Component c : components) {
            if (c instanceof OpenTimeComp) {
                panel.remove(c);
            }
        }
        revalidate();
        repaint();
    }
    public List<TimeSlot> getTimes() {
        List<TimeSlot> times = new ArrayList<> (Arrays.asList(new TimeSlot[7]));
        DayOfWeek day;
        LocalTime openTime;
        LocalTime closeTime;
        for (Component c : panel.getComponents()) {
            if (c instanceof OpenTimeComp && !((OpenTimeComp)c).isEmpty()) {
                for (int d : ((OpenTimeComp)c).getDays()) {
                    openTime = ((OpenTimeComp)c).getOpenTime();
                    closeTime = ((OpenTimeComp)c).getCloseTime();
                    times.set(d, new TimeSlot(TimeSlot.days[d], openTime, closeTime));
                }
            }
        }
        for (int i = 0; i < 7; i++) {
            if (times.get(i) == null)
                times.set(i, new TimeSlot(null, null, null));
        }
        return times;
    }
    public void unCheckBox(int id, int day) {
        for (Component c : panel.getComponents()) {
            if (c instanceof OpenTimeComp) {
                if (((OpenTimeComp)c).getId() == id)
                    continue;
                else {
                    if (((OpenTimeComp)c).getCheckBoxs()[day].isSelected() == true)
                        ((OpenTimeComp)c).getCheckBoxs()[day].setSelected(false);
                }
            }
        }
    }
    public void setTimes(List<TimeSlot> times) {
        for (TimeSlot time : times) {
            if (time == null || time.getDay() == null)
                continue;
            if (!checkPrevComp(time)) {
                OpenTimeComp newComp = new OpenTimeComp(this);
                panel.add(newComp);
                newComp.setOpenTime(time.getOpenTime());
                newComp.setCloseTime(time.getCloseTime());
                newComp.checkDay(time.getDay());
            }
        }
    }
    //check prev same time comp and check true
    private boolean checkPrevComp(TimeSlot time) {
        for (Component comp : panel.getComponents()) {
                if (comp instanceof OpenTimeComp) {
                    if (((OpenTimeComp)comp).getOpenTime().equals(time.getOpenTime()) && ((OpenTimeComp)comp).getCloseTime().equals(time.getCloseTime())) {
                        ((OpenTimeComp)comp).checkDay(time.getDay());
                        return true;
                    }
                }
            }
        return false;
    }
}










class SummitComp extends JPanel {
    ImageIcon normal = new ImageIcon("Java/lecture/src/images/recordImg/summit_normal.png");
    ImageIcon pressed = new ImageIcon("Java/lecture/src/images/recordImg/summit_hover.png");
    ImageIcon errorNormal = new ImageIcon("Java/lecture/src/images/recordImg/summit_error_normal.png");
    ImageIcon errorPressed = new ImageIcon("Java/lecture/src/images/recordImg/summit_error_pressed.png");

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