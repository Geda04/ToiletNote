package mainProgram;

import panels.main.MainPanel;
import panels.menu.toiletRecordEdit.ToiletRecordEditPanel;
import panels.menu.groupRecordEdit.GroupRecordEditPanel;
import panels.menu.share.ShareMenuPanel;
import panels.tab.TabPanel;
import toilet.Toilet;

import java.awt.*;
import javax.swing.*;

import files.*;

//todo
//check share functions


public class ToiletNote extends JFrame {
    public static int programWidth = 540;
    public static int programHeight = 960;
    public static int programHgap = programWidth / 18;
    public static Color[] colorTemplate = {new Color(52, 120, 246), new Color(235, 242, 255)};
    private static CardLayout cardLayout = new CardLayout();
    private static JPanel container = new JPanel();
    public static void ToMainPanel() {
        cardLayout.show(container, "MainPanel");
    }
    public static void ToTabPanel() {
        cardLayout.show(container, "TabPanel");
    }
    public static void ToToiletRecordEditPanel() {
        cardLayout.show(container, "ToiletRecordEditPanel");
    }
    public static void ToGroupRecordEditPanel() {
        cardLayout.show(container, "GroupRecordEditPanel");
    }
    public static void ToSharePanel() {
        cardLayout.show(container, "SharePanel");
    }

    ToiletNote() {
        setTitle("ToiletNote");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBackground(Color.WHITE);
        setResizable(false);
        container.setPreferredSize(new Dimension(programWidth, programHeight));
        container.setMaximumSize(new Dimension(programWidth, programHeight));
        container.setMinimumSize(new Dimension(programWidth, programHeight));
        container.setBackground(Color.WHITE);
        container.setLayout(cardLayout);
        container.add(new MainPanel(), "MainPanel");
        container.add(new TabPanel(), "TabPanel");
        container.add(new ToiletRecordEditPanel(), "ToiletRecordEditPanel");
        container.add(new GroupRecordEditPanel(), "GroupRecordEditPanel");
        container.add(new ShareMenuPanel(), "SharePanel");

        add(container);

        cardLayout.show(container, "MainPanel");
        pack();
        setVisible(true);
        
    }

    public static void main(String[] args) {
        AppData data = FileManager.loadData();
        AppData.setInstance(data);
        Toilet.initCount();


        ToiletNote program = new ToiletNote();
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            FileManager.saveData(AppData.getInstance());
        }));
    }
}