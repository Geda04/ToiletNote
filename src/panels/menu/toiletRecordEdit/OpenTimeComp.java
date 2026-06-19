package panels.menu.toiletRecordEdit;

import java.awt.*;
import javax.swing.*;

import java.util.List;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.time.DayOfWeek;
import java.time.LocalTime;
import java.awt.event.ItemEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import static mainProgram.ToiletNote.programWidth;
import static mainProgram.ToiletNote.programHeight;
import static mainProgram.ToiletNote.programHgap;


public class OpenTimeComp extends JPanel {
    private ImageIcon monNormal = new ImageIcon("Java\\lecture\\src\\images\\recordImg\\day_월_normal.png");
    private ImageIcon monPressed = new ImageIcon("Java\\lecture\\src\\images\\recordImg\\day_월_hover.png");
    private ImageIcon monSelected = new ImageIcon("Java\\lecture\\src\\images\\recordImg\\day_월_checked.png");
    private ImageIcon tueNormal = new ImageIcon("Java\\lecture\\src\\images\\recordImg\\day_화_normal.png");
    private ImageIcon tuePressed = new ImageIcon("Java\\lecture\\src\\images\\recordImg\\day_화_hover.png");
    private ImageIcon tueSelected = new ImageIcon("Java\\lecture\\src\\images\\recordImg\\day_화_checked.png");
    private ImageIcon wedNormal = new ImageIcon("Java\\lecture\\src\\images\\recordImg\\day_수_normal.png");
    private ImageIcon wedPressed = new ImageIcon("Java\\lecture\\src\\images\\recordImg\\day_수_hover.png");
    private ImageIcon wedSelected = new ImageIcon("Java\\lecture\\src\\images\\recordImg\\day_수_checked.png");
    private ImageIcon thuNormal = new ImageIcon("Java\\lecture\\src\\images\\recordImg\\day_목_normal.png");
    private ImageIcon thuPressed = new ImageIcon("Java\\lecture\\src\\images\\recordImg\\day_목_hover.png");
    private ImageIcon thuSelected = new ImageIcon("Java\\lecture\\src\\images\\recordImg\\day_목_checked.png");
    private ImageIcon friNormal = new ImageIcon("Java\\lecture\\src\\images\\recordImg\\day_금_normal.png");
    private ImageIcon friPressed = new ImageIcon("Java\\lecture\\src\\images\\recordImg\\day_금_hover.png");
    private ImageIcon friSelected = new ImageIcon("Java\\lecture\\src\\images\\recordImg\\day_금_checked.png");
    private ImageIcon satNormal = new ImageIcon("Java\\lecture\\src\\images\\recordImg\\day_토_normal.png");
    private ImageIcon satPressed = new ImageIcon("Java\\lecture\\src\\images\\recordImg\\day_토_hover.png");
    private ImageIcon satSelected = new ImageIcon("Java\\lecture\\src\\images\\recordImg\\day_토_checked.png");
    private ImageIcon sunNormal = new ImageIcon("Java\\lecture\\src\\images\\recordImg\\day_일_normal.png");
    private ImageIcon sunPressed = new ImageIcon("Java\\lecture\\src\\images\\recordImg\\day_일_hover.png");
    private ImageIcon sunSelected = new ImageIcon("Java\\lecture\\src\\images\\recordImg\\day_일_checked.png");
    private ImageIcon[] dayIcons = {
        monNormal, monPressed, monSelected,
        tueNormal, tuePressed, tueSelected,
        wedNormal, wedPressed, wedSelected,
        thuNormal, thuPressed, thuSelected,
        friNormal, friPressed, friSelected,
        satNormal, satPressed, satSelected,
        sunNormal, sunPressed, sunSelected,
    };
    private ImageIcon deleteNormal = new ImageIcon("Java\\lecture\\src\\images\\recordImg\\delete_normal.png");
    private ImageIcon deletePressed = new ImageIcon("Java\\lecture\\src\\images\\recordImg\\delete_hover.png");
    private int width = programWidth - 2 * programHgap;
    private int height = programHeight / 10;
    private JCheckBox mon = new JCheckBox();
    private JCheckBox tue = new JCheckBox();
    private JCheckBox wed = new JCheckBox();
    private JCheckBox thu = new JCheckBox();
    private JCheckBox fri = new JCheckBox();
    private JCheckBox sat = new JCheckBox();
    private JCheckBox sun = new JCheckBox();
    private JCheckBox[] dayCheckBoxes = {mon, tue, wed, thu, fri, sat, sun};
    private static int count = 0;
    private int id;
    private TimeSelectSlot openTime = new TimeSelectSlot();
    private TimeSelectSlot closeTime = new TimeSelectSlot();
    private JLabel to = new JLabel("~");
    private JButton delete = new JButton();
    public OpenTimeComp(TimeList superPanel) {
        setPreferredSize(new Dimension(width, height));
        setMaximumSize(new Dimension(width, height));
        setMinimumSize(new Dimension(width, height));
        setBackground(Color.WHITE);
        setLayout(new FlowLayout(FlowLayout.LEFT, 0, 0));
        
        //image resize
        for (ImageIcon image : dayIcons) {
            image.setImage(image.getImage().getScaledInstance(width / 9, height / 2, Image.SCALE_SMOOTH));
        }
        for (int i = 0; i < 7; i++) {
            dayCheckBoxes[i].setIcon(dayIcons[i * 3]);
            dayCheckBoxes[i].setPressedIcon(dayIcons[1 + i * 3]);
            dayCheckBoxes[i].setSelectedIcon(dayIcons[2 + i * 3]);
        }
        //daybutton event
        for (int i = 0; i < 7; i++) {
            final int idx = i;
            dayCheckBoxes[idx].addItemListener(e -> {
                if (e.getStateChange() == ItemEvent.SELECTED) {
                    superPanel.unCheckBox(id, idx);
                }
            });
        }

        for (JCheckBox day : dayCheckBoxes) {
            day.setPreferredSize(new Dimension(width / 7, height / 2));
            day.setMaximumSize(new Dimension(width / 7, height / 2));
            day.setMinimumSize(new Dimension(width / 7, height / 2));
            day.setOpaque(false);
            day.setBorder(BorderFactory.createEmptyBorder());
            day.setContentAreaFilled(false);
            day.setFocusPainted(false);
            add(day);
        }

        to.setPreferredSize(new Dimension(height /2, height / 2));
        to.setMaximumSize(new Dimension(height /2, height / 2));
        to.setMinimumSize(new Dimension(height /2, height / 2));
        to.setFont(new Font("맑은 고딕", Font.BOLD, 30));
        to.setHorizontalAlignment(JLabel.CENTER);
        to.setOpaque(false);
        to.setBorder(BorderFactory.createEmptyBorder());
        to.setForeground(Color.GRAY);
        deleteNormal.setImage(deleteNormal.getImage().getScaledInstance(programHeight / 40, programHeight / 40, Image.SCALE_SMOOTH));
        deletePressed.setImage(deletePressed.getImage().getScaledInstance(programHeight / 40, programHeight / 40, Image.SCALE_SMOOTH));
        delete.setPreferredSize(new Dimension(height /2, height / 2));
        delete.setMaximumSize(new Dimension(height /2, height / 2));
        delete.setMinimumSize(new Dimension(height /2, height / 2));
        delete.setIcon(deleteNormal);
        delete.setPressedIcon(deletePressed);
        delete.setOpaque(false);
        delete.setBorder(BorderFactory.createEmptyBorder());
        delete.setContentAreaFilled(false);
        delete.setFocusPainted(false);
        add(openTime);
        add(to);
        add(closeTime);
        add(delete);
        id = ++count;

        //delete Event
        delete.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                superPanel.eraseTimeSlot(id);
            }
        });
    }
    public static void resetCount() {
        count = 0;
    }
    public int getId() {
        return id;
    }
    public JCheckBox[] getCheckBoxs() {
        return dayCheckBoxes;
    }
    public boolean isEmpty() {
        for (JCheckBox day : dayCheckBoxes) {
            if (day.isSelected() == true)
                return false;
        }
        return true;
    }
    public List<Integer> getDays() {
        List<Integer> days = new ArrayList<Integer>();
        for (int i = 0; i < 7; i++) {
            if (dayCheckBoxes[i].isSelected() == true) {
                days.add(i);
            }
        }
        return days;
    }
    public LocalTime getOpenTime() {
        return openTime.getTime();
    }
    public LocalTime getCloseTime() {
        return closeTime.getTime();
    }
    public void checkDay(DayOfWeek day) {
        dayCheckBoxes[day.getValue() - 1].setSelected(true);
        return;
    }
    public void setOpenTime(LocalTime time) {
        openTime.setTime(time);
    }
    public void setCloseTime(LocalTime time) {
        closeTime.setTime(time);
    }
}







class TimeSelectSlot extends JPanel {
    private SpinnerDateModel hsm = new SpinnerDateModel(new Date(), null, null, Calendar.HOUR_OF_DAY);
    private JSpinner hour = new JSpinner(hsm);
    private JSpinner.DateEditor hde = new JSpinner.DateEditor(hour, "HH");
    private SpinnerDateModel msm = new SpinnerDateModel(new Date(), null, null, Calendar.MINUTE);
    private JSpinner min = new JSpinner(msm);
    private JSpinner.DateEditor mde = new JSpinner.DateEditor(min, "mm");
    JSpinner[] spinners = {hour, min};
    JSpinner.DateEditor[] editors = {hde, mde};
    private int width = programWidth / 2 - programHgap - (programHeight / 20);
    private int height = programHeight / 20;
    private JLabel colon = new JLabel(":");
    public TimeSelectSlot() {
        setPreferredSize(new Dimension(width, height));
        setMaximumSize(new Dimension(width, height));
        setMinimumSize(new Dimension(width, height));
        setOpaque(false);
        setBorder(BorderFactory.createEmptyBorder());
        setLayout(new FlowLayout(FlowLayout.LEFT, 0, 0));
        hour.setEditor(hde);
        min.setEditor(mde);
        for (JSpinner spinner : spinners) {
            spinner.setPreferredSize(new Dimension(width * 2 / 5, height));
            spinner.setMaximumSize(new Dimension(width * 2 / 5, height));
            spinner.setMinimumSize(new Dimension(width * 2 / 5, height));
            spinner.setOpaque(false);
            spinner.setBorder(BorderFactory.createEmptyBorder());
            for (Component c : spinner.getComponents()) {
                if (c instanceof JButton) {
                    spinner.remove(c);
                }
            }
        }
        for (JSpinner.DateEditor editor : editors) {
            editor.setFont(new Font("맑은 고딕", Font.BOLD, 30));editor.setForeground(Color.DARK_GRAY);
            editor.setOpaque(false);
            editor.getTextField().setOpaque(false);
            editor.getTextField().setBorder(BorderFactory.createEmptyBorder());
            editor.getTextField().setForeground(Color.DARK_GRAY);
            editor.getTextField().setFont(new Font("맑은 고딕", Font.BOLD, 30));
            editor.getTextField().setHorizontalAlignment(JTextField.CENTER);
        }
        hde.getTextField().addMouseWheelListener(e -> {
            Calendar cal = Calendar.getInstance();
            cal.setTime((Date) hour.getValue());
            cal.add(Calendar.HOUR_OF_DAY, e.getWheelRotation() < 0 ? 1 : -1);
            hour.setValue(cal.getTime());
        });
        mde.getTextField().addMouseWheelListener(e -> {
            Calendar cal = Calendar.getInstance();
            cal.setTime((Date) min.getValue());
            cal.add(Calendar.MINUTE, e.getWheelRotation() < 0 ? 1 : -1);
            min.setValue(cal.getTime());
        });
        colon.setPreferredSize(new Dimension(width / 5, height));
        colon.setMaximumSize(new Dimension(width / 5, height));
        colon.setMinimumSize(new Dimension(width / 5, height));
        colon.setFont(new Font("맑은 고딕", Font.BOLD, 30));
        colon.setHorizontalAlignment(JLabel.CENTER);
        colon.setOpaque(false);
        colon.setBorder(BorderFactory.createEmptyBorder());
        add(hour);
        add(colon);
        add(min);
        revalidate();
        repaint();
    }
    public LocalTime getTime() {
        Calendar hourCal = Calendar.getInstance();
        Calendar minCal = Calendar.getInstance();
        hourCal.setTime((Date) hour.getValue());
        minCal.setTime((Date) min.getValue());
        return LocalTime.of(
            hourCal.get(Calendar.HOUR_OF_DAY),
            minCal.get(Calendar.MINUTE)
        );
    }
    public void setTime(LocalTime time) {
        Calendar cal = Calendar.getInstance();
        cal.set(Calendar.HOUR_OF_DAY, time.getHour());
        cal.set(Calendar.MINUTE, time.getMinute());
        hour.setValue(cal.getTime());
        min.setValue(cal.getTime());
    }
}
