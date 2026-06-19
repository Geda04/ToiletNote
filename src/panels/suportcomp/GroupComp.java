package panels.suportcomp;

import java.awt.*;
import javax.swing.*;
import toilet.ToiletGroup;
import toilet.Toilet;
import files.AppData;
import static mainProgram.ToiletNote.programWidth;


//todo
//resize function needed;

public class GroupComp extends JPanel {
    private JLabel groupName = new JLabel();
    private JLabel groupCount = new JLabel();
    private int fontHeightName;
    private int fontHeightCount;
    public GroupComp(ToiletGroup group, Color color) {
        setBackground(color);
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        //create Name Panel
        JPanel namePanel = new JPanel();
        namePanel.setBackground(color);
        namePanel.setLayout(new BoxLayout(namePanel, BoxLayout.Y_AXIS));

        //creat Group Name and Count JLabels
        groupName.setText(group.getGroupName());
        groupName.setFont(new Font("맑은 고딕", Font.PLAIN, 20));
        FontMetrics fm = groupName.getFontMetrics(groupName.getFont());
        fontHeightName = fm.getHeight();
        groupName.setPreferredSize(new Dimension(programWidth, fontHeightName));
        groupName.setMaximumSize(new Dimension(programWidth, fontHeightName));
        groupName.setMinimumSize(new Dimension(programWidth, fontHeightName));
        groupName.setAlignmentX(LEFT_ALIGNMENT);

        groupCount.setText(group.getToiletIds().size() + " toilets");
        groupCount.setFont(new Font("맑은 고딕", Font.PLAIN, 16));
        fm = groupCount.getFontMetrics(groupCount.getFont());
        fontHeightCount = fm.getHeight();
        groupCount.setPreferredSize(new Dimension(programWidth, fontHeightCount));
        groupCount.setMaximumSize(new Dimension(programWidth, fontHeightCount));
        groupCount.setMinimumSize(new Dimension(programWidth, fontHeightCount));
        groupCount.setAlignmentX(LEFT_ALIGNMENT);
        
        //add name and count to name panel
        namePanel.add(groupName);
        namePanel.add(groupCount);

        //create list panel
        JPanel listPanel = new JPanel();
        listPanel.setBackground(color);
        listPanel.setLayout(new BoxLayout(listPanel, BoxLayout.Y_AXIS));
        for (Toilet toilet : AppData.getInstance().getToilets()) {
            if (group.getToiletIds().contains(toilet.getId())) {
                ToiletComp newComp = new ToiletComp(toilet, color);
                listPanel.add(newComp);
                listPanel.add(new Line(1));
            }
        }

        //add name panel and list panel to main panel
        namePanel.setAlignmentX(LEFT_ALIGNMENT);
        listPanel.setAlignmentX(LEFT_ALIGNMENT);
        add(namePanel);
        add(listPanel);
    }
}