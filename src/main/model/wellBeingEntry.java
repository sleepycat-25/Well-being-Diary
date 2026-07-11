package model;

import java.time.LocalDate;

// A single well-being entry with date, mental state, physical state, hours of sleep, 
// responses to questions on how users are feeling, and personal notes.
public class WellBeingEntry {

    private LocalDate date;
    private int mentalState;
    private int physicalState;
    private int sleepDuration;
    private String happinessResponse;
    private String sadnessResponse;
    private String anxietyResponse;
    private String personalNote;
    // idk abt the questionnaires and personal notes
    
    // EFFECTS: contructs a single well-being entry with null date, mental state score of 0, 
    //          physical state score of 0, 0 hours of sleep, empty reponse about happiness, 
    //          empty response about sadness, empty response about anxiety, and empty personal note.
    public WellBeingEntry() {
        this.date = null;
        this.mentalState = 0;
        this.physicalState = 0;
        this.sleepDuration = 0;
        this.happinessResponse = " ";
        this.sadnessResponse = " ";
        this.anxietyResponse = " ";
        this.personalNote = " ";
    }

    // MODIFIES: this
    // EFFECTS: sets mentalState to the given value
    public void setMentalState(int state) {
        // stub
    }

    // MODIFIES: this
    // EFFECTS: sets physicalState to the given Value
    public void setPhysicalState(int state) {
        // stub
    }

    // MODIFIES: this
    // EFFECTS: sets the sleepDuration to the given Value
    public void setSleepDuration(int hours) {
        // stub
    }

    // REQUIRES: response is not null
    // MODIFIES: this
    // EFFECTS: sets the happinessResponse to response
    public void addHappinessResponse(String response) {
        // stub 
    }

    // REQUIRES: response is not null
    // MODIFIES: this
    // EFFECTS: sets the sadnessResponse to response
    public void addSadnessResponse(String response) {
        // stub 
    }

    // REQUIRES: response is not null
    // MODIFIES: this
    // EFFECTS: sets the anxietyResponse to response
    public void addAnxietyResponse(String response) {
        // stub 
    }

    // REQUIRES: note is not null
    // MODIFIES: this
    // EFFECTS: sets the personalNote to note
    public void addPersonalNote(String note) {
        // stub 
    }

    // EFFECTS: returns the date in which the entry is created
    public LocalDate getDate() {
        return date; // stub
    }

    // EFFECTS: returns the user's mental state, from a scale of 1 to 10
    public int getMentalState() {
        return mentalState; // stub
    }

    // EFFECTS: returns the user's physical state, from a scale of 1 to 10
    public int getPhysicalState() {
        return physicalState; // stub
    }

    // EFFECTS: returns the user's sleep duration (hours)
    public int getSleepDuration() {
        return sleepDuration; // stub
    }

    // EFFECTS: returns the user's response to the question "What makes you happy today?"
    public String getHappinessResponse() {
        return happinessResponse; // stub
    }

    // EFFECTS: returns the user's response to the question "What makes you sad today?"
    public String getSadnessResponse() {
        return sadnessResponse; // stub
    }

    // EFFECTS: returns the user's response to the question "What makes you anxious today?"
    public String getAnxietyResponse() {
        return anxietyResponse; // stub
    }

    // EFFECTS: returns the user's personal note
    public String getPersonalNote() {
        return personalNote; // stub
    }
}
