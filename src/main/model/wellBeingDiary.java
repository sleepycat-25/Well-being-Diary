package model;

import java.util.ArrayList;
import java.util.List;

// A well-being diary containing a collection of well-being entries
public class wellBeingDiary {
    private List<wellBeingEntry> entries;

    // constructor 
    public wellBeingDiary() {
        entries = new ArrayList<>();
    }

    // EFFECTS: returns the list of entries that have been logged
    public List<wellBeingEntry> getEntries() {
        return entries;
    }
}