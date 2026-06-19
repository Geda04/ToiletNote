package panels.main;

import javax.swing.*;
import java.awt.Color;
import java.awt.Dimension;
import java.util.List;

import files.AppData;
import toilet.ToiletGroup;
import utils.TimeObserver;
import toilet.Toilet;
import panels.suportcomp.GroupComp;
import panels.suportcomp.ToiletComp;

import static mainProgram.ToiletNote.colorTemplate;
import static mainProgram.ToiletNote.programHeight;
import static mainProgram.ToiletNote.programWidth;


public class ListComp extends JScrollPane {
    private ToiletC toiletList = new ToiletC();
    private GroupC groupList = new GroupC();
    private NoToilet notoilet = new NoToilet();
    private NoGroup nogroup = new NoGroup();
    public ListComp() {
        setPreferredSize(new Dimension(programWidth, programHeight - programHeight / 10 - 2));
        setMaximumSize(new Dimension(programWidth, programHeight - programHeight / 10 - 2));
        setMinimumSize(new Dimension(programWidth, programHeight - programHeight / 10 - 2));
        getVerticalScrollBar().setUnitIncrement(30);
        setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createEmptyBorder());
    }
    public void update() {
        TimeObserver.getInstance().removeAllComps();
        toiletList = new ToiletC();
        groupList = new GroupC();
        if (AppData.getInstance().getGroups().size() > 0)
            getViewport().setView(groupList);
        else
            if (AppData.getInstance().getToilets().size() > 0)
                getViewport().setView(toiletList);
            else
                getViewport().setView(notoilet);
        TimeObserver.getInstance().checkAll();
        revalidate();
        repaint();
    }

    public ToiletC getToiletList() {
        return toiletList;
    }
    
    public void SwitchViewToGroups() {
        if (AppData.getInstance().getGroups().size() == 0)
            getViewport().setView(nogroup);
        else
            getViewport().setView(groupList);
    }

    public void SwitchViewToToilets() {
        if (AppData.getInstance().getToilets().size() == 0)
            getViewport().setView(notoilet);
        else
            getViewport().setView(toiletList);
    }


}



class GroupC extends JPanel {
    private List<ToiletGroup> groups = AppData.getInstance().getGroups();

    public GroupC() {
        setPreferredSize(new Dimension(programWidth, programHeight - programHeight / 10 - 2));
        setMaximumSize(new Dimension(programWidth, programHeight - programHeight / 10 - 2));
        setMinimumSize(new Dimension(programWidth, programHeight - programHeight / 10 - 2));
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createEmptyBorder());
        Color[] colors = {Color.WHITE, colorTemplate[1]};
        int count = 0;
        for (ToiletGroup group : groups) {
            GroupComp newComp = new GroupComp(group, colors[count % colors.length]);
            add(newComp);
            count++;
        }
    }
}

class ToiletC extends JPanel {
    private List<Toilet> toilets = AppData.getInstance().getToilets();

    public ToiletC() {
        setPreferredSize(new Dimension(programWidth, programHeight - programHeight / 10 - 2));
        setMaximumSize(new Dimension(programWidth, programHeight - programHeight / 10 - 2));
        setMinimumSize(new Dimension(programWidth, programHeight - programHeight / 10 - 2));
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createEmptyBorder());
        int count = 0;
        Color[] colors = {Color.WHITE, colorTemplate[1]};
        for (Toilet toilet : toilets) {
            ToiletComp newComp = new ToiletComp(toilet, colors[count % colors.length]);
            TimeObserver.getInstance().addComp(newComp);
            add(newComp);
            count++;
        }
    }
}

class NoGroup extends JLabel {
    public NoGroup() {
        setPreferredSize(new Dimension(programWidth, programHeight - programHeight / 10 - 2));
        setMaximumSize(new Dimension(programWidth, programHeight - programHeight / 10 - 2));
        setMinimumSize(new Dimension(programWidth, programHeight - programHeight / 10 - 2));
        setText("No Group");
        setHorizontalAlignment(JLabel.CENTER);
        setVerticalAlignment(JLabel.CENTER);
        setBorder(BorderFactory.createEmptyBorder());
        setBackground(Color.GRAY);
        setForeground(Color.LIGHT_GRAY);
    }
}

class NoToilet extends JLabel {
    public NoToilet() {
        setPreferredSize(new Dimension(programWidth, programHeight - programHeight / 10 - 2));
        setMaximumSize(new Dimension(programWidth, programHeight - programHeight / 10 - 2));
        setMinimumSize(new Dimension(programWidth, programHeight - programHeight / 10 - 2));
        setText("No Toilet");
        setHorizontalAlignment(JLabel.CENTER);
        setVerticalAlignment(JLabel.CENTER);
        setBorder(BorderFactory.createEmptyBorder());
        setBackground(Color.GRAY);
        setForeground(Color.LIGHT_GRAY);
    }
}
