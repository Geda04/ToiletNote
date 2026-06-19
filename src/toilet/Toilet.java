package toilet;

import java.lang.String;
import java.util.List;
import java.io.Serializable;

import files.AppData;


public class Toilet implements Serializable {
    private static int count = 0;
    private int id;
    private String name;
    private String choseong;
    private String location;
    private String notes = "ㅤ";
    private List<TimeSlot> timeSlots;

    public Toilet(String name, String choseong, String location, String notes, List<TimeSlot> timeSlots) {
        this.id = ++count;
        this.name = name;
        this.choseong = choseong;
        this.location = location;
        this.notes = notes;
        this.timeSlots = timeSlots;
    }
    public Toilet(String name, String choseong, String location, List<TimeSlot> timeSlots) {
        this.id = ++count;
        this.name = name;
        this.choseong = choseong;
        this.location = location;
        this.timeSlots = timeSlots;
    }
    public Toilet() {
        this.id = ++count;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String n) {
        name = n;
    }
    public String getChoseong() {
        return choseong;
    }
    public void setChoseong(String c) {
        choseong = c;
    }
    public String getLocation() {
        return location;
    }
    public void setLocation(String l) {
        location = l;
    }
    public String getNotes() {
        return notes;
    }
    public void setNotes(String n) {
        notes = n;
    }
    public List<TimeSlot> getTimeSlots() {
        return timeSlots;
    }
    public void setTimeSlots(List<TimeSlot> list) {
        timeSlots = list;
    } 
    public boolean isOpen(int day) {
        if (timeSlots == null) return false;
        return timeSlots.get(day).isOpenAt();
    }
    public static void initCount() {
        count = AppData.getInstance().getToilets().size() - 1;
    }
}
