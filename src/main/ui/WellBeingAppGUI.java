package ui;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

import java.awt.*;
import java.awt.event.*;
import java.io.IOException;

import javax.swing.JMenu;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JCheckBoxMenuItem;
import javax.swing.JRadioButtonMenuItem;
import javax.swing.AbstractButton;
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
import model.WellBeingEntry;
import persistence.JsonReader;
import persistence.JsonWriter;

// Sources:
// https://stackoverflow.com/questions/13094771/java-swing-panel-layout 
// https://stackoverflow.com/questions/1234912/how-to-programmatically-close-a-jframe
// https://www.geeksforgeeks.org/java/java-swing-jpanel-with-examples/
// https://www.geeksforgeeks.org/java/java-jframe/ 
// https://www.geeksforgeeks.org/software-engineering/jpanel-vs-jframe/ 
// https://www.geeksforgeeks.org/advance-java/java-actionlistener-in-awt/ 
// https://docs.oracle.com/javase/tutorial/uiswing/examples/components/MenuDemoProject/src/components/MenuDemo.java
// https://docs.oracle.com/javase/tutorial/displayCode.html?code=
// https://docs.oracle.com/javase/tutorial/uiswing/examples/components/ButtonDemoProject/src/components/ButtonDemo.java
// https://docs.oracle.com/javase/tutorial/uiswing/examples/components/FrameDemoProject/src/components/FrameDemo.java
// https://www.geeksforgeeks.org/java/java-joptionpane/
// https://www.geeksforgeeks.org/java/stringbuilder-class-in-java-with-examples/ 
// https://www.geeksforgeeks.org/java/java-swing-jtextarea/ 
// https://www.geeksforgeeks.org/java/java-awt-borderlayout-class/ 

@ExcludeFromJacocoGeneratedReport
// Graphical User Interface of Well-Being app
public class WellBeingAppGUI extends JFrame implements ActionListener {

    private WellBeingDiary diary;
    private JPanel buttonPanel;
    private JPanel entriesPanel;
    private JTextArea spaceForEntries;
    private JButton loadEntriesButton;
    private JButton viewEntriesButton;
    private JButton newEntryButton;
    private JButton quitButton;

    private static final String JSON_STORE = "./data/diary.json";
    private JsonReader jsonReader;
    private JsonWriter jsonWriter;

    public WellBeingAppGUI() {
        this.setTitle("WELL-BEING DIARY");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(900, 600);
        diary = new WellBeingDiary();

        jsonReader = new JsonReader(JSON_STORE);
        jsonWriter = new JsonWriter(JSON_STORE);

        buttonPanel = new JPanel(); // to store the buttons
        add(buttonPanel, BorderLayout.NORTH);

        entriesPanel = new JPanel();
        spaceForEntries = new JTextArea();
        entriesPanel.add(spaceForEntries);
        add(entriesPanel, BorderLayout.CENTER);

        loadEntriesButton = new JButton("Load saved entries");
        loadEntriesButton.addActionListener(this);

        viewEntriesButton = new JButton("View existing entries");
        viewEntriesButton.addActionListener(this);

        newEntryButton = new JButton("Create a new entry");
        newEntryButton.addActionListener(this);

        quitButton = new JButton("Quit");
        quitButton.addActionListener(this);

        buttonPanel.add(loadEntriesButton);
        buttonPanel.add(viewEntriesButton);
        buttonPanel.add(newEntryButton);
        buttonPanel.add(quitButton);

        this.setVisible(true);
    }

    

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == quitButton) {
            JOptionPane.showMessageDialog(this, "Hope to see you again! You're awesome!");
            dispose();
        } else if (e.getSource() == loadEntriesButton) {
            loadEntries();
        } else if (e.getSource() == viewEntriesButton) {
            viewEntries();
        } else if (e.getSource() == newEntryButton) {
            // TO-DO
        }
    }

    // EFFECTS: load entries from file
    private void loadEntries() {
        try {
            diary = jsonReader.read();
            JOptionPane.showMessageDialog(this, "Entries loaded from " + JSON_STORE);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Unable to read from file: " + JSON_STORE);
        }
    }

    // EFFECTS: view existing entries, if any
    private void viewEntries() {
        if (diary.getEntries().isEmpty()) {
            JOptionPane.showMessageDialog(this, "You currently have no entries");
        } else {
            StringBuilder sb = new StringBuilder();
            for (WellBeingEntry e : diary.getEntries()) {
                sb.append("Date: " + e.getDate() + "\n");
                sb.append("Mental State: " + e.getMentalState() + "\n");
                sb.append("Physical State: " + e.getPhysicalState() + "\n");
                sb.append("Sleep Duration: " + e.getSleepDuration() + "\n");
                sb.append("Happiness Response: " + e.getHappinessResponse() + "\n");
                sb.append("Sadness response: " + e.getSadnessResponse() + "\n");
                sb.append("Anxiety response: " + e.getAnxietyResponse() + "\n");
                sb.append("Personal note: " + e.getPersonalNote() + "\n");
                sb.append("----------------------------------------------------- \n");
            }
            spaceForEntries.setText(sb.toString());
            
        }
    }

}
