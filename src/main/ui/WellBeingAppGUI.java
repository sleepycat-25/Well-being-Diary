package ui;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

import java.awt.*;
import java.awt.event.*;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import javax.swing.JCheckBoxMenuItem;
import javax.swing.JRadioButtonMenuItem;
import javax.swing.ButtonGroup;
import javax.swing.JMenuBar;
import javax.swing.KeyStroke;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.JScrollPane;
import javax.swing.JFrame;

import model.WellBeingDiary;

// Sources:
// https://docs.oracle.com/javase/tutorial/uiswing/examples/components/MenuDemoProject/src/components/MenuDemo.java
// https://stackoverflow.com/questions/13094771/java-swing-panel-layout 
// https://www.geeksforgeeks.org/java/java-swing-jpanel-with-examples/
// https://www.geeksforgeeks.org/java/java-jframe/ 
// https://www.geeksforgeeks.org/software-engineering/jpanel-vs-jframe/ 

@ExcludeFromJacocoGeneratedReport
// Graphical User Interface of Well-Being app
public class WellBeingAppGUI extends JFrame implements ActionListener, ItemListener {

    private WellBeingDiary diary;
    private JFrame frame;
    private JPanel panel;
    private JButton loadEntriesButton;
    private JButton newEntryButton;
    private JButton quitButton;

    public WellBeingAppGUI() {
        diary = new WellBeingDiary();

        frame = new JFrame("Well-being diary");

        panel = new JPanel();

        loadEntriesButton = new JButton("Load saved entries");
        newEntryButton = new JButton("Create a new entry");
        quitButton = new JButton("Quit");
    }

    @Override
    public void itemStateChanged(ItemEvent e) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'itemStateChanged'");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'actionPerformed'");
    }

}
