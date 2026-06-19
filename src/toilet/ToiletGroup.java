package toilet;

import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;

public class ToiletGroup implements Serializable {
    private String groupName;
    private List<Integer> toiletIds = new ArrayList<Integer>();
    public ToiletGroup(String groupName) {
        this.groupName = groupName;
    }
    public ToiletGroup(String groupName, List<Integer> ids) {
        this.groupName = groupName;
        this.toiletIds = ids;
    }
    public String getGroupName() {
        return groupName;
    }
    public void setGroupName(String n) {
        groupName = n;
    }
    public void push(int toiletId) {
        toiletIds.add(toiletId);
    }
    public void remove(int toiletId) {
        toiletIds.remove(Integer.valueOf(toiletId));
    }
    public List<Integer> getToiletIds() {
        return toiletIds;
    }
    public void setToiletIds(List<Integer> ids) {
        toiletIds = ids;
    }
    public int getSize() {
        return toiletIds.size();
    }
}
