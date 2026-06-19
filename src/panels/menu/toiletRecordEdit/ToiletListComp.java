package panels.menu.toiletRecordEdit;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.*;
import java.util.List;


import panels.menu.TopComp;
import toilet.Toilet;
import utils.Updater;
import files.AppData;
import panels.suportcomp.ToiletComp_edit;
import events.ToTab;

import static mainProgram.ToiletNote.programHeight;
import static mainProgram.ToiletNote.programWidth;
import static mainProgram.ToiletNote.programHgap;
import static mainProgram.ToiletNote.colorTemplate;




public class ToiletListComp extends JPanel {
    private TopComp topComp = new TopComp("화장실 편집");
    private ToiletList toiletList = new ToiletList();
    private AddComp addComp = new AddComp();
    private ToiletRecordEditPanel parent;
    public ToiletListComp(ToiletRecordEditPanel parent) {
        this.parent = parent;
        Updater.add(this);
        setPreferredSize(new Dimension(programWidth, programHeight));
        setMaximumSize(new Dimension(programWidth, programHeight));
        setMinimumSize(new Dimension(programWidth, programHeight));
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBackground(Color.WHITE);



        add(topComp);
        add(toiletList);
        add(addComp);

        //events
        topComp.getComponent(0).addMouseListener(new ToTab());
        addComp.getComponent(0).addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                parent.ToRecordPanel();
            }
        });
        if (AppData.getInstance().getToilets().size() != 0)
            for (Component c : toiletList.getList().getComponents()) {
                ((ToiletComp_edit)c).getComponent(2).addMouseListener(new MouseAdapter() {
                    @Override
                    public void mouseClicked(MouseEvent e) {
                        parent.ToEditPanel(((ToiletComp_edit)c).getToilet().getId());
                    }
                });
            }
    }
    public void update() {
        toiletList.update();
        if (AppData.getInstance().getToilets().size() != 0)
            for (Component c : toiletList.getList().getComponents()) {
                ((ToiletComp_edit)c).getComponent(2).addMouseListener(new MouseAdapter() {
                    @Override
                    public void mouseClicked(MouseEvent e) {
                        parent.ToEditPanel(((ToiletComp_edit)c).getToilet().getId());
                    }
                });
            }
    }
}







class ToiletList extends JScrollPane {
    private ToiletC list = new ToiletC();
    private NoToilet noToilet = new NoToilet();
    public ToiletList() {
        getVerticalScrollBar().setUnitIncrement(30);
        setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createEmptyBorder());
        if (AppData.getInstance().getToilets().size() == 0)
            getViewport().setView(noToilet);
        else
            getViewport().setView(list);
    }
    public void update() {
        list = new ToiletC();
        if (AppData.getInstance().getToilets().size() == 0)
            getViewport().setView(noToilet);
        else
            getViewport().setView(list);
    }
    public ToiletC getList() {
        return list;
    }
}






class ToiletC extends JPanel {
    private List<Toilet> toilets = AppData.getInstance().getToilets();
    public ToiletC() {
        setPreferredSize(new Dimension(programWidth, programHeight * 9 / 10));
        setMaximumSize(new Dimension(programWidth, programHeight * 9 / 10));
        setMinimumSize(new Dimension(programWidth, programHeight * 9 / 10));
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createEmptyBorder());
        int count = 0;
        Color[] colors = {Color.WHITE, colorTemplate[1]};
        for (Toilet toilet : toilets) {
            ToiletComp_edit newComp = new ToiletComp_edit(toilet, colors[count % colors.length]);
            add(newComp);
            count++;
        }
    }
}



class NoToilet extends JLabel {
    public NoToilet() {
        setText("No Toilet");
        setPreferredSize(new Dimension(programWidth, programHeight * 9 / 10));
        setMaximumSize(new Dimension(programWidth, programHeight * 9 / 10));
        setMinimumSize(new Dimension(programWidth, programHeight * 9 / 10));
        setHorizontalAlignment(JLabel.CENTER);
        setVerticalAlignment(JLabel.CENTER);
        setBorder(BorderFactory.createEmptyBorder());
        setBackground(Color.WHITE);
        setForeground(Color.LIGHT_GRAY);
    }
}



class AddComp extends JPanel {
    ImageIcon normal = new ImageIcon("Java/lecture/src/images/listImg/record_btn_normal.png");
    ImageIcon pressed = new ImageIcon("Java/lecture/src/images/listImg/record_btn_pressed.png");
    private JButton summitButton = new JButton(normal);
    public AddComp() {
        setPreferredSize(new Dimension(programWidth, programHeight / 20));
        setMaximumSize(new Dimension(programWidth, programHeight / 20));
        setMinimumSize(new Dimension(programWidth, programHeight / 20));
        setBackground(Color.WHITE);
        setLayout(new FlowLayout(FlowLayout.LEFT, programHgap, 0));
        summitButton.setPreferredSize(new Dimension(programWidth - 2 * programHgap, programHeight / 20));
        summitButton.setMaximumSize(new Dimension(programWidth - 2 * programHgap, programHeight / 20));
        summitButton.setMinimumSize(new Dimension(programWidth - 2 * programHgap, programHeight / 20));
        summitButton.setPressedIcon(pressed);
        summitButton.setOpaque(false);
        summitButton.setBorder(BorderFactory.createEmptyBorder());
        summitButton.setContentAreaFilled(false);
        summitButton.setFocusPainted(false);
        add(summitButton);
        //event needed at super panel
    }
}