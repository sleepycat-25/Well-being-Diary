package ui;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

import java.awt.*;
import java.awt.event.*;
import java.io.FileNotFoundException;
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
import javax.swing.JLabel;
import model.Event;
import model.EventLog;
import model.WellBeingDiary;
import model.WellBeingEntry;
import model.exceptions.InvalidStateExceptions;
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
// https://www.geeksforgeeks.org/java/jlabel-java-swing/
// https://stackoverflow.com/questions/5895829/resizing-image-in-java
// https://stackoverflow.com/questions/39849984/what-is-a-numberformatexception-and-how-can-i-fix-it
// https://docs.oracle.com/javase/tutorial/uiswing/events/windowlistener.html 
// https://docs.oracle.com/javase/8/docs/api/java/awt/event/WindowAdapter.html 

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
    private JButton saveButton;
    private JButton quitButton;
    private JButton lowestMentalStateButton;
    private JLabel image;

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

        entriesPanel = new JPanel();
        spaceForEntries = new JTextArea(30, 60);
        spaceForEntries.setEditable(false);

        JScrollPane scrollableEntriesArea = new JScrollPane(spaceForEntries);

        entriesPanel.add(scrollableEntriesArea);

        add(entriesPanel, BorderLayout.CENTER);

        ImageIcon icon = new ImageIcon("image/wellbeing.png");
        Image original = icon.getImage();
        Image scaledImage = original.getScaledInstance(100, 100, Image.SCALE_SMOOTH);

        ImageIcon smallIcon = new ImageIcon(scaledImage);
        image = new JLabel(smallIcon);
        entriesPanel.add(image);
        image.setVisible(false);

        initializeButtons();
        this.addWindowListener(new WindowCloseListener());

        this.setVisible(true);
    }

    // EFFECTS: initializes buttons
    private void initializeButtons() {
        buttonPanel = new JPanel(); // to store the buttons
        add(buttonPanel, BorderLayout.NORTH);

        loadEntriesButton = new JButton("Load entries");
        loadEntriesButton.addActionListener(this);

        viewEntriesButton = new JButton("View existing entries");
        viewEntriesButton.addActionListener(this);

        newEntryButton = new JButton("Create a new entry");
        newEntryButton.addActionListener(this);

        saveButton = new JButton("Save");
        saveButton.addActionListener(this);

        lowestMentalStateButton = new JButton("Get entry with lowest mental state");
        lowestMentalStateButton.addActionListener(this);

        quitButton = new JButton("Quit");
        quitButton.addActionListener(this);

        buttonPanel.add(loadEntriesButton);
        buttonPanel.add(viewEntriesButton);
        buttonPanel.add(newEntryButton);
        buttonPanel.add(saveButton);
        buttonPanel.add(lowestMentalStateButton);
        buttonPanel.add(quitButton);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == quitButton) {
            JOptionPane.showMessageDialog(this, "Hope to see you again! You're awesome!");
            // printEvents();
            dispose();
        } else if (e.getSource() == loadEntriesButton) {
            loadEntries();
        } else if (e.getSource() == viewEntriesButton) {
            viewEntries();
        } else if (e.getSource() == newEntryButton) {
            createEntry();
        } else if (e.getSource() == saveButton) {
            saveEntries();
        } else if (e.getSource() == lowestMentalStateButton) {
            loadLowestMentalStateEntry();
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

    // MODIFIES: diary
    // EFFECTS: lets users create a new entry
    private void createEntry() {
        WellBeingEntry entry = new WellBeingEntry();

        if (!inputMentalState(entry)) {
            return; // an invalid input cancels the entry
        }

        if (!inputPhysicalState(entry)) {
            return;
        }

        if (!inputSleepDuration(entry)) {
            return;
        }

        addResponses(entry);
        diary.addEntry(entry);
        viewEntries();
        image.setVisible(true);
    }

    // MODIFIES: entry
    // EFFECTS: lets users input their mental state, or throw an exception if invalid
    private boolean inputMentalState(WellBeingEntry entry) {
        try {
            String mentalStateInput = JOptionPane.showInputDialog(this,
                    "How would you rate your mental state today (1-10)?");
            int mentalState = Integer.parseInt(mentalStateInput); // convert string to integer
            entry.setMentalState(mentalState);
            return true;
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Error: Mental state should be a number between 1 to 10");
            return false;
        } catch (InvalidStateExceptions e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
            return false;
        }
    }

    // MODIFIES: entry
    // EFFECTS: lets users input their physical state, or throw an exception if invalid
    private boolean inputPhysicalState(WellBeingEntry entry) {
        try {
            String physicalStateInput = JOptionPane.showInputDialog(this,
                    "How would you rate your physical state today (1-10)?");
            int physicalState = Integer.parseInt(physicalStateInput); // convert string to integer
            entry.setPhysicalState(physicalState);
            return true;
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Error: Physical state should be a number between 1 to 10");
            return false;
        } catch (InvalidStateExceptions e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
            return false;
        }
    }

    // MODIFIES: entry
    // EFFECTS: lets users input their sleep duration, or throw an exception if invalid
    private boolean inputSleepDuration(WellBeingEntry entry) {
        try {
            String sleepDurationInput = JOptionPane.showInputDialog(this, "How many hours did you sleep last night?");
            int hours = Integer.parseInt(sleepDurationInput);
            entry.setSleepDuration(hours);
            return true;
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Error: Sleep duration must be an integer");
            return false;
        }
    }

    // MODIFIES: entry
    // EFFECTS: lets users add responses to what makes them happy, sad, and anxious, 
    //          as well as any personal note they'd like to add
    private void addResponses(WellBeingEntry entry) {
        String happinessResponseInput = JOptionPane.showInputDialog(this, "What makes you happy today?");
        entry.addHappinessResponse(happinessResponseInput);

        String sadnessResponseInput = JOptionPane.showInputDialog(this, "What makes you sad today?");
        entry.addSadnessResponse(sadnessResponseInput);

        String anxietyResponseInput = JOptionPane.showInputDialog(this, "What makes you anxious today?");
        entry.addAnxietyResponse(anxietyResponseInput);

        String personalNoteInput = JOptionPane.showInputDialog(this,
                "Please feel free to add any personal notes about your well-being today!");
        entry.addPersonalNote(personalNoteInput);
    }

    // EFFECTS: Saves the user's entries to json
    private void saveEntries() {
        try {
            jsonWriter.open();
            jsonWriter.write(diary);
            jsonWriter.close();
            JOptionPane.showMessageDialog(this, "Saved diary to " + JSON_STORE);
        } catch (FileNotFoundException e) {
            JOptionPane.showMessageDialog(this, "Unable to write to file: " + JSON_STORE);
        }
    }

    // MODIFIES: this
    // EFFECTS: Shows a pop up showing the entry with the lowest mental state
    private void loadLowestMentalStateEntry() {
        WellBeingEntry entry = diary.getEntryWithLowestMentalState();

        if (entry == null) {
            JOptionPane.showMessageDialog(this, "You currently have no entries");
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append("ENTRY WITH LOWEST MENTAL STATE \n");
            sb.append("Date: " + entry.getDate() + "\n");
            sb.append("Mental State: " + entry.getMentalState() + "\n");
            sb.append("Physical State: " + entry.getPhysicalState() + "\n");
            sb.append("Sleep Duration: " + entry.getSleepDuration() + "\n");
            sb.append("Happiness Response: " + entry.getHappinessResponse() + "\n");
            sb.append("Sadness response: " + entry.getSadnessResponse() + "\n");
            sb.append("Anxiety response: " + entry.getAnxietyResponse() + "\n");
            sb.append("Personal note: " + entry.getPersonalNote() + "\n");

            JOptionPane.showMessageDialog(this, sb.toString());
        }
    }

    private class WindowCloseListener extends WindowAdapter {

        @Override
        public void windowClosing(WindowEvent e) {
            printEvents();
        }

        private void printEvents() {
            for (Event e : EventLog.getInstance()) {
                System.out.println(e);
            }
        }
    }

}
