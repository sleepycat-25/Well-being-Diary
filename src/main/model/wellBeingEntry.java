package model;

import java.time.LocalDate;

// A single well-being entry with date, mental state, physical state, hours of sleep, 
// questionnaires, and personal notes.
public class wellBeingEntry {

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
    public wellBeingEntry() {
        this.date = null;
        this.mentalState = 0;
        this.physicalState = 0;
        this.sleepDuration = 0;
        this.happinessResponse = null;
        this.sadnessResponse = null;
        this.anxietyResponse = null;
        this.personalNote = null;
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

    public String happinessResponse() {
        return happinessResponse; // stub
    }

    public String sadnessResponse() {
        return sadnessResponse; // stub
    }

    public String anxietyResponse() {
        return anxietyResponse; // stub
    }

    public String personalNote() {
        return personalNote; // stub
    }
}
