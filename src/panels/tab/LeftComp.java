package panels.tab;

import java.awt.*;
import javax.swing.*;

import static files.AppData.getInstance;
import panels.suportcomp.Line;

import static mainProgram.ToiletNote.programWidth;
import static mainProgram.ToiletNote.programHgap;

public class LeftComp extends JPanel {
    private JLabel toilet = new JLabel("저장된 화장실");
    private JLabel group = new JLabel("저장된 그룹");
    private JLabel toiletCount = new JLabel(getInstance().getToilets().size() + "개");
    private JLabel groupCount = new JLabel(getInstance().getGroups().size() + "개");
    private int fontHeightToilet;
    private int fontHeightToiletCount;
    private int fontHeightGroup;
    private int fontHeightGroupCount;
    public LeftComp() {
        setBackground(Color.WHITE);
        setLayout(new FlowLayout(FlowLayout.LEFT, programHgap, 0));

        
        toilet.setFont(new Font("맑은 고딕", Font.BOLD, 18));
        FontMetrics fm = toilet.getFontMetrics(toilet.getFont());
        fontHeightToilet = fm.getHeight();
        toilet.setPreferredSize(new Dimension((programWidth - 3 * programHgap) / 2, fontHeightToilet * 2));
        toilet.setMaximumSize(new Dimension((programWidth - 3 * programHgap) / 2, fontHeightToilet * 2));
        toilet.setMinimumSize(new Dimension((programWidth - 3 * programHgap) / 2, fontHeightToilet * 2));
        toilet.setForeground(Color.LIGHT_GRAY);
        toilet.setHorizontalAlignment(JLabel.LEFT);
        toilet.setAlignmentX(JLabel.LEFT_ALIGNMENT);

        
        group.setFont(new Font("맑은 고딕", Font.BOLD, 18));
        fm = group.getFontMetrics(group.getFont());
        fontHeightGroup = fm.getHeight();
        group.setPreferredSize(new Dimension((programWidth - 3 * programHgap) / 2, fontHeightGroup * 2));
        group.setMaximumSize(new Dimension((programWidth - 3 * programHgap) / 2, fontHeightGroup * 2));
        group.setMinimumSize(new Dimension((programWidth - 3 * programHgap) / 2, fontHeightGroup * 2));
        group.setForeground(Color.LIGHT_GRAY);
        group.setHorizontalAlignment(JLabel.LEFT);
        group.setAlignmentX(JLabel.LEFT_ALIGNMENT);

        
        toiletCount.setFont(new Font("맑은 고딕", Font.BOLD, 18));
        fm = toiletCount.getFontMetrics(toiletCount.getFont());
        fontHeightToiletCount = fm.getHeight();
        toiletCount.setPreferredSize(new Dimension((programWidth - 3 * programHgap) / 2, fontHeightToiletCount * 2));
        toiletCount.setMaximumSize(new Dimension((programWidth - 3 * programHgap) / 2, fontHeightToiletCount * 2));
        toiletCount.setMinimumSize(new Dimension((programWidth - 3 * programHgap) / 2, fontHeightToiletCount * 2));
        toiletCount.setForeground(Color.BLACK);
        toiletCount.setHorizontalAlignment(JLabel.RIGHT);
        toiletCount.setAlignmentX(JLabel.RIGHT_ALIGNMENT);

        
        groupCount.setFont(new Font("맑은 고딕", Font.BOLD, 18));
        fm = groupCount.getFontMetrics(groupCount.getFont());
        fontHeightGroupCount = fm.getHeight();
        groupCount.setPreferredSize(new Dimension((programWidth - 3 * programHgap) / 2, fontHeightGroupCount * 2));
        groupCount.setMaximumSize(new Dimension((programWidth - 3 * programHgap) / 2, fontHeightGroupCount * 2));
        groupCount.setMinimumSize(new Dimension((programWidth - 3 * programHgap) / 2, fontHeightGroupCount * 2));
        groupCount.setForeground(Color.BLACK);
        groupCount.setHorizontalAlignment(JLabel.RIGHT);
        groupCount.setAlignmentX(JLabel.RIGHT_ALIGNMENT);

        Line toiletLine = new Line(1, programHgap);
        Line groupLine = new Line(1, programHgap);

        add(toilet);
        add(toiletCount);
        add(toiletLine);
        add(group);
        add(groupCount);
        add(groupLine);
    }
}
