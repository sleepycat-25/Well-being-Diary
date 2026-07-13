package ui;

import model.WellBeingDiary;

import java.util.Scanner;

// Sources:
// https://www.w3schools.com/java/java_user_input.asp 

// A console-based Well-being application
public class WellBeingApp {

    private WellBeingDiary diary;
    private Scanner scanner; // to get user input 

    public WellBeingApp() {
        diary = new WellBeingDiary();
        scanner = new Scanner(System.in); // creates a scanner object
    }

    // MODIFIES: this
    // EFFECTS: runs the application
    public void runApp() {
        System.out.println("Hey there! Hope you're doing well!");
    }

    // EFFECTS: display the menu optiions when users open the app
    private void displayMenu() {
        // stub
    }

}
