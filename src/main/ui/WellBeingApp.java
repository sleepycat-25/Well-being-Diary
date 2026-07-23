package ui;

import model.WellBeingDiary;
import model.WellBeingEntry;
import model.exceptions.InvalidStateExceptions;
import persistence.JsonReader;
import persistence.JsonWriter;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

// Code adapted from:
// https://github.students.cs.ubc.ca/CPSC210/TellerApp/blob/main/src/main/ca/ubc/cpsc210/bank/ui/TellerApp.java
// https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo.git 

// Additional resources:
// https://www.w3schools.com/java/java_user_input.asp 
// https://www.w3schools.com/java/java_strings_specchars.asp 
// https://www.w3schools.com/java/ref_scanner_nextint.asp 

// A console-based Well-being application
@ExcludeFromJacocoGeneratedReport
public class WellBeingApp {

    private static final String JSON_STORE = "./data/diary.json";
    private WellBeingDiary diary;
    private Scanner scanner; // to get user input
    private JsonWriter jsonWriter;
    private JsonReader jsonReader;

    public WellBeingApp() {
        diary = new WellBeingDiary();
        scanner = new Scanner(System.in); // creates a scanner object to read what the user types

        jsonWriter = new JsonWriter(JSON_STORE);
        jsonReader = new JsonReader(JSON_STORE);
        runApp();
    }

    // MODIFIES: this
    // EFFECTS: runs the application
    public void runApp() {
        boolean appRunning = true;
        System.out.println("Hey there! Hope you're doing well!");

        while (appRunning) {
            displayMenu();

            System.out.println("Select an option!");
            String command = scanner.nextLine(); // string input

            if (command.equals("q")) {
                appRunning = false;
            } else {
                processCommand(command);
            }
        }
        System.out.println("You're awesome! Hope to see you again!");
    }

    // MODIFIES: this
    // EFFECTS: displays the menu options when users open the app
    private void displayMenu() {
        System.out.println("\n Menu");
        System.out.println("\t 'c' : create a new entry");
        System.out.println("\t 'v' : view existing entries");
        System.out.println("\t 'd' : delete an entry");
        System.out.println("\t 'e': edit an entry");
        System.out.println("\t 's' : save diary to file");
        System.out.println("\t 'l' : load diary from file");
        System.out.println("\t 'm' : get entry with lowest mental state");
        System.out.println("\t 'q' : quit");
    }

    // MODIFIES: this
    // EFFECTS: processes user input
    private void processCommand(String command) {
        if (command.equals("c")) {
            createNewEntry();
        } else if (command.equals("v")) {
            viewEntries();
        } else if (command.equals("d")) {
            deleteAnEntry();
        } else if (command.equals("e")) {
            editAnEntry();
        } else if (command.equals("s")) {
            saveDiary();
        } else if (command.equals("l")) {
            loadDiary();
        } else if (command.equals("m")) {
            viewEntryLowestMentalState();
        } else {
            System.out.println("Invalid command");
        }
    }

    // MODIFIES: this
    // EFFECTS: creates new entry and asks users questions
    private void createNewEntry() {
        WellBeingEntry newEntry = new WellBeingEntry();

        inputScores(newEntry);

        inputResponses(newEntry);

        diary.addEntry(newEntry);
        System.out.println("Entry added to your diary!");
    }

    // MODIFIES: this
    // EFFECTS: processes integer inputs
    private void inputScores(WellBeingEntry entry) {
        inputMentalState(entry);

        inputPhysicalState(entry);

        System.out.println("How many hours did you sleep last night?");
        int hoursOfSleep = scanner.nextInt();
        scanner.nextLine(); // cleaning up the leftover from nextInt()
        entry.setSleepDuration(hoursOfSleep);
        System.out.println("Sleep duration: " + entry.getSleepDuration() + " hours");
    }

    // MODIFIES: entry
    // EFFECTS: ask user to input mental state.
    // if the value is invalid, it will keep asking until the user enters a valid
    // value
    private void inputMentalState(WellBeingEntry entry) {
        boolean inputValid = false; // user has not entered anything yet

        while (!inputValid) {
            System.out
                    .println("How are you mentally feeling from 1 to 10 today (1 means terrible, 10 means amazing!)?");
            int mentalStateRespond = scanner.nextInt();
            try {
                entry.setMentalState(mentalStateRespond);
                inputValid = true; // will never reach this if an exception is thrown (!true = false)
            } catch (InvalidStateExceptions e) {
                System.out.println(e.getMessage());
            }
        }

        System.out.println("Mental state (1-10): " + entry.getMentalState());
    }

    // MODIFIES: entry
    // EFFECTS: ask user to input physical state.
    // if the value is invalid, it will keep asking until the user enters a valid
    // value
    private void inputPhysicalState(WellBeingEntry entry) {
        boolean inputValid = false;

        while (!inputValid) {
            System.out.println(
                    "How are you physically feeling from 1 to 10 today (1 means terrible, 10 means amazing!)?");
            int physicalStateRespond = scanner.nextInt();
            try {
                entry.setPhysicalState(physicalStateRespond);
                inputValid = true;
            } catch (InvalidStateExceptions e) {
                System.out.println(e.getMessage());
            }
        }
        System.out.println("Physical state (1-10): " + entry.getPhysicalState());
    }

    // MODIFIES: this
    // EFFECTS: processes string inputs
    private void inputResponses(WellBeingEntry entry) {
        System.out.println("What makes you happy today?");
        String happinessResponse = scanner.nextLine();
        entry.addHappinessResponse(happinessResponse);
        System.out.println("What makes me happy today: " + entry.getHappinessResponse());

        System.out.println("What makes you sad today?");
        String sadnessResponse = scanner.nextLine();
        entry.addSadnessResponse(sadnessResponse);
        System.out.println("What makes me sad today: " + entry.getSadnessResponse());

        System.out.println("What makes you anxious today?");
        String anxietyResponse = scanner.nextLine();
        entry.addAnxietyResponse(anxietyResponse);
        System.out.println("What makes me anxious today: " + entry.getAnxietyResponse());

        System.out.println("Please write a personal note about your well-being today!");
        String note = scanner.nextLine();
        entry.addPersonalNote(note);
        System.out.println("Personal note: " + entry.getPersonalNote());
    }

    // MODIFIES: this
    // EFFECTS: lets users view entries
    private void viewEntries() {
        if (diary.getEntries().isEmpty()) {
            System.out.println("You currently have no entries");
        } else {
            for (WellBeingEntry e : diary.getEntries()) {
                System.out.println("Date: " + e.getDate());
                System.out.println("  Mental State: " + e.getMentalState());
                System.out.println("  Physical State: " + e.getPhysicalState());
                System.out.println("  Sleep Duration: " + e.getSleepDuration());
                System.out.println("  What makes me happy: " + e.getHappinessResponse());
                System.out.println("  What makes me sad: " + e.getSadnessResponse());
                System.out.println("  What makes me anxious: " + e.getAnxietyResponse());
                System.out.println("  Personal note: " + e.getPersonalNote());
                System.out.println("=================================================");
            }
        }
    }

    // MODIFIES: this
    // EFFECTS: lets users delete an existing entry
    private void deleteAnEntry() {
        if (diary.getEntries().isEmpty()) {
            System.out.println("You currently have no entries");
        } else {
            for (int i = 0; i < diary.getEntries().size(); i++) {
                System.out.println((i + 1) + ": " + diary.getEntries().get(i).getDate());
            }
            System.out.println("Type the number of the entry you'd like to delete!"); // fix the wording later maybe

            int entryNum = scanner.nextInt();
            scanner.nextLine(); // clean up leftover new line

            WellBeingEntry toDelete = diary.getEntries().get(entryNum - 1);
            diary.deleteEntry(toDelete);
            System.out.println("Entry deleted");
        }
    }

    // MODIFIES: this
    // EFFECTS: lets users edit an existing entry
    private void editAnEntry() {
        if (diary.getEntries().isEmpty()) {
            System.out.println("You currently have no entries");
        } else {
            for (int i = 0; i < diary.getEntries().size(); i++) {
                System.out.println((i + 1) + ": " + diary.getEntries().get(i).getDate());
            }
            System.out.println("Type the number of the entry you'd like to edit!"); // fix the wording later maybe

            int entryNum = scanner.nextInt();
            scanner.nextLine(); // clean up leftover new line

            WellBeingEntry toEdit = diary.getEntries().get(entryNum - 1);

            displayEditMenu();

            String editCommand = scanner.nextLine();

            executeEditCommand(editCommand, toEdit);

        }
    }

    // EFFECTS: displays edit commands
    private void displayEditMenu() {
        System.out.println("What do you want to edit?");
        System.out.println("'m' -> mental state");
        System.out.println("'p' -> physical state");
        System.out.println("'s' -> sleep duration");
        System.out.println("'hr' -> happiness response");
        System.out.println("'sr' -> sadness response");
        System.out.println("'ar' -> anxiety response");
        System.out.println("'pr' -> personal note");
    }

    // REQUIRES: entry is not null
    // MODIFIES: entry
    // EFFECTS: processes edit command
    private void executeEditCommand(String editCommand, WellBeingEntry entry) {
        if (editCommand.equals("m")) {
            editMentalState(entry);
        } else if (editCommand.equals("p")) {
            editPhysicalState(entry);
        } else if (editCommand.equals("s")) {
            editSleepDuration(entry);
        } else if (editCommand.equals("hr")) {
            editHappinessResponse(entry);
        } else if (editCommand.equals("sr")) {
            editSadnesssResponse(entry);
        } else if (editCommand.equals("ar")) {
            editAnxietyResponse(entry);
        } else if (editCommand.equals("pr")) {
            editPersonalNote(entry);
        } else {
            System.out.println("Invalid command");
        }
    }

    // REQUIRES: entry is not null
    // MODIFIES: entry
    // EFFECTS: lets users edit the mental state of an entry
    private void editMentalState(WellBeingEntry entry) {
        System.out.println("Type your new mental state score!");
        int newMentalState = scanner.nextInt();
        scanner.nextLine();
        try {
            entry.setMentalState(newMentalState);
            System.out.println("Update successful!");
        } catch (InvalidStateExceptions e) {
            System.out.println(e.getMessage());
        }
    }

    // REQUIRES: entry is not null
    // MODIFIES: entry
    // EFFECTS: lets users edit the physical state of an entry
    private void editPhysicalState(WellBeingEntry entry) {
        System.out.println("Type your new physical state score!");
        int newPhysicalState = scanner.nextInt();
        scanner.nextLine();
        try {
            entry.setPhysicalState(newPhysicalState);
            System.out.println("Update successful!");
        } catch (InvalidStateExceptions e) {
            System.out.println(e.getMessage());
        }
    }

    // REQUIRES: entry is not null
    // MODIFIES: entry
    // EFFECTS: lets users edit the sleep duration of an entry
    private void editSleepDuration(WellBeingEntry entry) {
        System.out.println("Type your new sleep duration!");
        int newSleepDuration = scanner.nextInt();
        scanner.nextLine();
        entry.setSleepDuration(newSleepDuration);
        System.out.println("Update successful!");
    }

    // REQUIRES: entry is not null
    // MODIFIES: entry
    // EFFECTS: lets users edit the happiness response of an entry
    private void editHappinessResponse(WellBeingEntry entry) {
        System.out.println("So what makes you happy today?");
        String newHappinessResponse = scanner.nextLine();
        entry.addHappinessResponse(newHappinessResponse);
        System.out.println("Update successful!");
    }

    // REQUIRES: entry is not null
    // MODIFIES: entry
    // EFFECTS: lets users edit the sadness response of an entry
    private void editSadnesssResponse(WellBeingEntry entry) {
        System.out.println("So what makes you sad today?");
        String newSadnessResponse = scanner.nextLine();
        entry.addSadnessResponse(newSadnessResponse);
        System.out.println("Update successful!");
    }

    // REQUIRES: entry is not null
    // MODIFIES: entry
    // EFFECTS: lets users edit the anxiety response of an entry
    private void editAnxietyResponse(WellBeingEntry entry) {
        System.out.println("So what makes you anxious today?");
        String newAnxietyResponse = scanner.nextLine();
        entry.addAnxietyResponse(newAnxietyResponse);
        System.out.println("Update successful!");
    }

    // REQUIRES: entry is not null
    // MODIFIES: entry
    // EFFECTS: lets users edit the personal note of an entry
    private void editPersonalNote(WellBeingEntry entry) {
        System.out.println("What do you want to change your personal note to?");
        String newPersonalNote = scanner.nextLine();
        entry.addPersonalNote(newPersonalNote);
        System.out.println("Update successful");
    }

    // EFFECTS: displays the entry with the lowest mental state, or a message if entry is null
    private void viewEntryLowestMentalState() {
        WellBeingEntry lowestMentalStateEntry = diary.getEntryWithLowestMentalState();
        if (lowestMentalStateEntry == null) {
            System.out.println("You currently have no entries");
        } else {
            System.out.println("Entry with lowest mental state: ");
            System.out.println(" Date : " + lowestMentalStateEntry.getDate());
            System.out.println(" Mental state : " + lowestMentalStateEntry.getMentalState());
            System.out.println(" Physical state : " + lowestMentalStateEntry.getPhysicalState());
            System.out.println(" Sleep duration : " + lowestMentalStateEntry.getSleepDuration());
            System.out.println(" Happiness response : " + lowestMentalStateEntry.getHappinessResponse());
            System.out.println(" Sadness response : " + lowestMentalStateEntry.getSadnessResponse());
            System.out.println(" Anxiety response : " + lowestMentalStateEntry.getAnxietyResponse());
            System.out.println(" Personal note : " + lowestMentalStateEntry.getPersonalNote());
        }
    }

    // EFFECTS: saves the diary to file
    private void saveDiary() {
        try {
            jsonWriter.open();
            jsonWriter.write(diary);
            jsonWriter.close();
            System.out.println("Saved diary to " + JSON_STORE);
        } catch (FileNotFoundException e) {
            System.out.println("Unable to write to file: " + JSON_STORE);
        }
    }
    

    // MODIFIES: this
    // EFFECTS: loads the diary from file
    private void loadDiary() {
        try {
            diary = jsonReader.read();
            System.out.println("Loaded diary from " + JSON_STORE);
        } catch (IOException e) {
            System.out.println("Unable to read from file: " + JSON_STORE);
        }
    }

}
