package ui;

import model.WellBeingDiary;
import model.WellBeingEntry;

import java.util.Scanner;

// Code adapted from:
// https://github.students.cs.ubc.ca/CPSC210/TellerApp/blob/main/src/main/ca/ubc/cpsc210/bank/ui/TellerApp.java

// Additional sources:
// https://www.w3schools.com/java/java_user_input.asp 
// https://www.w3schools.com/java/java_strings_specchars.asp 
// https://www.w3schools.com/java/ref_scanner_nextint.asp 

// A console-based Well-being application
public class WellBeingApp {

    private WellBeingDiary diary;
    private Scanner scanner; // to get user input 

    public WellBeingApp() {
        diary = new WellBeingDiary();
        scanner = new Scanner(System.in); // creates a scanner object to read what the user types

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

    // EFFECTS: displays the menu optiions when users open the app
    private void displayMenu() {
        System.out.println("\n Menu");
        System.out.println("\t 'c' : create a new entry");
        System.out.println("\t 'v' : view existing entries");
        System.out.println( "\t 'd' : delete an entry");
        System.out.println("\t 'e': edit an entry");
        System.out.println("\t 'q' : quit");
    }

    // EFFECTS: processes user input 
    private void processCommand(String command) {
        if (command.equals("c")) {
            createNewEntry();
        } else if (command.equals("v")) {
            viewEntries();
        }  else if (command.equals("d")) {
            deleteAnEntry();
        } else if (command.equals("e")) {
            editAnEntry();
        } else {
            System.out.println("Invalid command");
        }
    }

    // EFFECTS: creates new entry and asks users questions
    private void createNewEntry() {
        WellBeingEntry newEntry = new WellBeingEntry();

        System.out.println("How are you mentally feeling from 1 to 10 today (1 means terrible, 10 means amazing!)?");
        int mentalStateRespond = scanner.nextInt();
        newEntry.setMentalState(mentalStateRespond);
        System.out.println("Mental state (1-10): " + newEntry.getMentalState());

        System.out.println("How are you physically feeling from 1 to 10 today (1 means terrible, 10 means amazing!)?");
        int physicalStateRespond = scanner.nextInt();
        newEntry.setPhysicalState(physicalStateRespond);
        System.out.println("Physical state (1-10): " + newEntry.getPhysicalState());

        System.out.println("How many hours did you sleep last night?");
        int hoursOfSleep = scanner.nextInt();
        scanner.nextLine(); // cleaning up the leftover from nextInt()
        newEntry.setSleepDuration(hoursOfSleep);
        System.out.println("Sleep duration: " + newEntry.getSleepDuration() + " hours");

        System.out.println("What makes you happy today?");
        String happinessResponse = scanner.nextLine();
        newEntry.addHappinessResponse(happinessResponse);
        System.out.println("What makes me happy today: " + newEntry.getHappinessResponse());

        System.out.println("What makes you sad today?");
        String sadnessResponse = scanner.nextLine();
        newEntry.addSadnessResponse(sadnessResponse);
        System.out.println("What makes me sad today: " + newEntry.getSadnessResponse());

        System.out.println("What makes you anxious today?");
        String anxietyResponse = scanner.nextLine();
        newEntry.addAnxietyResponse(anxietyResponse);
        System.out.println("What makes me anxious today: " + newEntry.getAnxietyResponse());

        System.out.println("Please write a personal note about your well-being today!");
        String note = scanner.nextLine();
        newEntry.addPersonalNote(note);
        System.out.println("Personal note: " + newEntry.getPersonalNote());

        diary.addEntry(newEntry);
        System.out.println("Entry added to your diary!");
    }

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

            System.out.println("What do you want to edit?");
            System.out.println("'m' -> mental state");
            System.out.println("'p' -> physical state");
            System.out.println("'s' -> sleep duration");
            System.out.println("'hr' -> happiness response");
            System.out.println("'sr' -> sadness response");
            System.out.println("'ar' -> anxiety response");
            System.out.println("'pr' -> personal note");

            String editCommand = scanner.nextLine();
            if (editCommand.equals("m")) {
                editMentalState(toEdit);
            } else if (editCommand.equals("p")) {
                editPhysicalState(toEdit);
            } else if (editCommand.equals("s")) {
                editSleepDuration(toEdit);
            } else if (editCommand.equals("hr")) {
                editHappinessResponse(toEdit);
            } else if (editCommand.equals("sr")) {
                editSadnesssResponse(toEdit);
            } else if (editCommand.equals("ar")) {
                editAnxietyResponse(toEdit);
            } else if (editCommand.equals("pr")) {
                editPersonalNote(toEdit);
            } else {
                System.out.println("Invalid command");
            }
        }
    }

    private void editMentalState(WellBeingEntry entry) {
        System.out.println("Type your new mental state score!");
        int newMentalState = scanner.nextInt();
        scanner.nextLine();
        entry.setMentalState(newMentalState);
        System.out.println("Update successful!");
    }

    private void editPhysicalState(WellBeingEntry entry) {
        System.out.println("Type your new physical state score!");
        int newPhysicallState = scanner.nextInt();
        scanner.nextLine();
        entry.setPhysicalState(newPhysicallState);
        System.out.println("Update successful!");
    }

    private void editSleepDuration(WellBeingEntry entry) {
        System.out.println("Type your new sleep duration!");
        int newSleepDuration = scanner.nextInt();
        scanner.nextLine();
        entry.setSleepDuration(newSleepDuration);
        System.out.println("Update successful!");
    }

    private void editHappinessResponse(WellBeingEntry entry) {
        System.out.println("So what makes you happy today?");
        String newHappinessResponse = scanner.nextLine();
        entry.addHappinessResponse(newHappinessResponse);
        System.out.println("Update successful!");
    }

    private void editSadnesssResponse(WellBeingEntry entry) {
        System.out.println("So what makes you sad today?");
        String newSadnessResponse = scanner.nextLine();
        entry.addSadnessResponse(newSadnessResponse);
        System.out.println("Update successful!");
    }

    private void editAnxietyResponse(WellBeingEntry entry) {
        System.out.println("So what makes you anxious today?");
        String newAnxietyResponse = scanner.nextLine();
        entry.addAnxietyResponse(newAnxietyResponse);
        System.out.println("Update successful!");
    }

    private void editPersonalNote(WellBeingEntry entry) {
        System.out.println("What do you want to change your personal note to?");
        String newPersonalNote = scanner.nextLine();
        entry.addPersonalNote(newPersonalNote);
        System.out.println("Update successful");
    }
    
    
}
