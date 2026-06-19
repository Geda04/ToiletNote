package utils;

import panels.main.MainPanel;
import panels.menu.toiletRecordEdit.ToiletListComp;
import panels.tab.TabPanel;
import panels.menu.groupRecordEdit.GroupListComp;
import panels.menu.groupRecordEdit.GroupRecordEditComp;
import panels.menu.share.ShareMenuPanel;

public class Updater {
    private static MainPanel mainPanel;
    private static ToiletListComp toiletListComp;
    private static TabPanel tabPanel;
    private static GroupListComp groupListComp;
    private static GroupRecordEditComp groupRecordEditComp;
    private static ShareMenuPanel shareMenuPanel;
    public static void update() {
        //listComp update
        mainPanel.update();
        toiletListComp.update();
        tabPanel.update();
        groupListComp.update();
        groupRecordEditComp.update();
        shareMenuPanel.update();
    }
    public static void add(MainPanel mp) {
        mainPanel = mp;
    }
    public static void add(ToiletListComp tlc) {
        toiletListComp = tlc;
    }
    public static void add(TabPanel leftc) {
        tabPanel = leftc;
    }
    public static void add(GroupListComp glc) {
        groupListComp = glc;
    }
    public static void add(GroupRecordEditComp Grec) {
        groupRecordEditComp = Grec;
    }
    public static void add(ShareMenuPanel smp) {
        shareMenuPanel = smp;
    }
}
