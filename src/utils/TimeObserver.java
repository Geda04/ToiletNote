package utils;

import javax.swing.Timer;
import java.util.ArrayList;
import java.util.List;
import java.time.DayOfWeek;
import java.time.LocalDate;

import panels.suportcomp.ToiletComp;

public class TimeObserver {
    private static TimeObserver instance = new TimeObserver();
    private List<ToiletComp> comps = new ArrayList<ToiletComp>();
    private Timer timer;
    private DayOfWeek today;
    public TimeObserver() {
        timer = new Timer(15000, e -> checkAll());
        timer.setInitialDelay(0);
        timer.start();
    }
    public static TimeObserver getInstance() { return instance; }
    public void checkAll() {
        today = LocalDate.now().getDayOfWeek();
        for (ToiletComp tc : comps) {
            if (tc.getToilet().isOpen(today.getValue() - 1)) {
                tc.setOpen();
            }
            else {
                tc.setClosed();
            }
        }
    }
    public void addComp(ToiletComp tc) {
        comps.add(tc);
    }
    public void removeAllComps() {
        comps.clear();
    }
}