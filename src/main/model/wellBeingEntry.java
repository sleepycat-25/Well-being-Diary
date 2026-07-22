package model;

import java.time.LocalDate;

import org.json.JSONObject;

import model.exceptions.InvalidStateExceptions;
import persistence.Writable;

// Sources:
// https://www.w3schools.com/java/java_date.asp 
// https://github.students.cs.ubc.ca/CPSC210/TellerAppRobust.git

// A single well-being entry with date, mental state, physical state, hours of sleep, 
// responses to questions on how users are feeling, and personal notes.
public class WellBeingEntry implements Writable {

    private LocalDate date;
    private int mentalState;
    private int physicalState;
    private int sleepDuration;
    private String happinessResponse;
    private String sadnessResponse;
    private String anxietyResponse;
    private String personalNote;
    
    // EFFECTS: contructs a single well-being entry with today's date, mental state score of 0, 
    //          physical state score of 0, 0 hours of sleep, empty response about happiness, 
    //          empty response about sadness, empty response about anxiety, and empty personal note.
    public WellBeingEntry() {
        this.date = LocalDate.now();
        this.mentalState = 0;
        this.physicalState = 0;
        this.sleepDuration = 0;
        this.happinessResponse = "";
        this.sadnessResponse = "";
        this.anxietyResponse = "";
        this.personalNote = "";
    }

    // note: a second "constructor" made while working through JsonReader because we 
    //       want to preserve the date that was saved.
    // EFFECTS: contructs a single well-being entry with given date and default values.
    public WellBeingEntry(LocalDate date) {
        this.date = date;
        this.mentalState = 0;
        this.physicalState = 0;
        this.sleepDuration = 0;
        this.happinessResponse = "";
        this.sadnessResponse = "";
        this.anxietyResponse = "";
        this.personalNote = "";
    }

    // MODIFIES: this
    // EFFECTS: sets mentalState to the given value (1-10)
    public void setMentalState(int state) throws InvalidStateExceptions {
        if (1 > state || state > 10) {
            throw new InvalidStateExceptions("Mental state must be from 1 to 10 (inclusive)");
        }
        
        this.mentalState = state;
    }

    // MODIFIES: this
    // EFFECTS: sets physicalState to the given Value (1-10)
    public void setPhysicalState(int state) throws InvalidStateExceptions {
        if (1 > state || state > 10) {
            throw new InvalidStateExceptions("Physical state must be from 1 to 10 (inclusive)");
        }

        this.physicalState = state;
    }

    // MODIFIES: this
    // EFFECTS: sets the sleepDuration to the given Value
    public void setSleepDuration(int hours) {
        this.sleepDuration = hours;
    }

    // REQUIRES: response is not null
    // MODIFIES: this
    // EFFECTS: sets the happinessResponse to response
    public void addHappinessResponse(String response) {
        this.happinessResponse = response;
    }

    // REQUIRES: response is not null
    // MODIFIES: this
    // EFFECTS: sets the sadnessResponse to response
    public void addSadnessResponse(String response) {
        this.sadnessResponse = response;
    }

    // REQUIRES: response is not null
    // MODIFIES: this
    // EFFECTS: sets the anxietyResponse to response
    public void addAnxietyResponse(String response) {
        this.anxietyResponse = response;
    }

    // REQUIRES: note is not null
    // MODIFIES: this
    // EFFECTS: sets the personalNote to note
    public void addPersonalNote(String note) {
        this.personalNote = note;
    }

    // EFFECTS: returns the date in which the entry is created
    public LocalDate getDate() {
        return date; 
    }

    // EFFECTS: returns the user's mental state, from a scale of 1 to 10
    public int getMentalState() {
        return mentalState; 
    }

    // EFFECTS: returns the user's physical state, from a scale of 1 to 10
    public int getPhysicalState() {
        return physicalState; 
    }

    // EFFECTS: returns the user's sleep duration (hours)
    public int getSleepDuration() {
        return sleepDuration; 
    }

    // EFFECTS: returns the user's response to the question "What makes you happy today?"
    public String getHappinessResponse() {
        return happinessResponse; 
    }

    // EFFECTS: returns the user's response to the question "What makes you sad today?"
    public String getSadnessResponse() {
        return sadnessResponse; 
    }

    // EFFECTS: returns the user's response to the question "What makes you anxious today?"
    public String getAnxietyResponse() {
        return anxietyResponse; 
    }

    // EFFECTS: returns the user's personal note
    public String getPersonalNote() {
        return personalNote; 
    }

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("date", date.toString());
        json.put("mentalState", mentalState);
        json.put("physicalState", physicalState);
        json.put("sleepDuration", sleepDuration);
        json.put("happinessResponse", happinessResponse);
        json.put("sadnessResponse", sadnessResponse);
        json.put("anxietyResponse", anxietyResponse);
        json.put("personalNote", personalNote);

        return json;
    }
}
