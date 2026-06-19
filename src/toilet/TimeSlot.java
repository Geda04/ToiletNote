package toilet;

import java.time.DayOfWeek;
import java.time.LocalTime;
import java.io.Serializable;

public class TimeSlot implements Serializable {
    private DayOfWeek day;
    private LocalTime openTime;
    private LocalTime closeTime;
    public static DayOfWeek[] days = {DayOfWeek.MONDAY, DayOfWeek.TUESDAY, DayOfWeek.WEDNESDAY, DayOfWeek.THURSDAY, DayOfWeek.FRIDAY, DayOfWeek.SATURDAY, DayOfWeek.SUNDAY};
    
    public TimeSlot(DayOfWeek day, LocalTime openTime, LocalTime closeTime) {
        this.day = day;
        this.openTime = openTime;
        this.closeTime = closeTime;
    }
    public DayOfWeek getDay() {
        return day;
    }
    public LocalTime getOpenTime() {
        return openTime;
    }
    public LocalTime getCloseTime() {
        return closeTime;
    }
    public boolean isOpenAt() {
        LocalTime now = LocalTime.now();
        if (openTime == null || closeTime == null || day == null) {
            return false;
        }
        return now.isAfter(openTime) && now.isBefore(closeTime);
    }
}
