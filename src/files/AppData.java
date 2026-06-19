package files;

import toilet.Toilet;
import toilet.ToiletGroup;

import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;

public class AppData implements Serializable {
    public static AppData instance = new AppData();
    private List<Toilet> toilets = new ArrayList<Toilet>();
    private List<ToiletGroup> groups = new ArrayList<ToiletGroup>();
    public AppData() {}

    public void pushToilet(Toilet toilet) {
        toilets.add(toilet);
    }
    public void popToilet(int toiletId) {
        for (ToiletGroup group : groups) {
            group.getToiletIds().removeIf(e -> e == toiletId);
        }
        toilets.remove(toiletId);
        for (int i = toiletId; i < toilets.size(); i++) {
            toilets.get(i).setId(i);
        }
        Toilet.initCount();
    }
    public Toilet getToilet(int id) {
        for (Toilet t : toilets) {
            if (t.getId() == id)
                return t;
        }
        return new Toilet(null, null, null, null);
    }
    public List<Toilet> getToilets() {
        return toilets;
    }
    public void pushGroup(ToiletGroup group) {
        groups.add(group);
    }
    public void popGroup(String name) {
        groups.removeIf(g -> g.getGroupName().equals(name));
    }
    public List<ToiletGroup> getGroups() {
        return groups;
    }
    public ToiletGroup getGroup(String name) {
        for (ToiletGroup group : groups) {
            if (group.getGroupName().equals(name))
                return group;
        }
        return new ToiletGroup(null);
    }
    public static AppData getInstance() {
        return instance;
    }
    public static void setInstance(AppData data) {
        instance = data;
    }
    public boolean GroupExists(String name) {
        for (ToiletGroup g : groups) {
            if (g.getGroupName().equals(name))
                return true;
        }
        return false;
    }
    public boolean ToiletExists(String name) {
        for (Toilet t : toilets) {
            if (t.getName().equals(name))
                return true;
        }
        return false;
    }
}