package model;

import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;
import persistence.Writable;

// A well-being diary containing a collection of well-being entries
public class WellBeingDiary implements Writable {
    private List<WellBeingEntry> entries;

    // EFFECTS: construct a wellbeing diary with a collection of entries
    public WellBeingDiary() {
        entries = new ArrayList<>();
    }

    // EFFECTS: returns the list of entries that have been logged
    public List<WellBeingEntry> getEntries() {
        return entries;
    }

    // REQUIRES: entry is not null
    // MODIFIES: this
    // EFFECTS: adds a new entry to the diary
    public void addEntry(WellBeingEntry entry) {
        entries.add(entry);

        EventLog.getInstance().logEvent(new Event("An entry was added to the well-being diary"));
    }

    // REQUIRES: entry is not null
    // MODIFIES: this 
    // EFFECTS: removes entry from the list of entries in the diary, 
    //          if the entry is in the list of entries
    public void deleteEntry(WellBeingEntry entry) {
        if (entries.contains(entry)) {
            entries.remove(entry);

            EventLog.getInstance().logEvent(new Event("An entry was deleted from the well-being diary"));
        }
    }

    // MODIFIES: this 
    // EFFECTS: returns entry with lowest mental state. Returns null if entries is empty
    public WellBeingEntry getEntryWithLowestMentalState() {
        if (!entries.isEmpty()) {
            WellBeingEntry entryLowestMentalState = entries.get(0);
            for (int i = 1; i < entries.size(); i++) {
                if (entryLowestMentalState.getMentalState() >  entries.get(i).getMentalState()) {
                    entryLowestMentalState = entries.get(i);
                }
            }
            EventLog.getInstance().logEvent(new Event("The entry with lowest mental state was retrieved"));
            return entryLowestMentalState;
        } else {
            return null;
        }
    }


    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("entries", entriesToJson());
        return json;
    }

    // EFFECTS: returns entries in this diary as a JSON array
    private JSONArray entriesToJson() {
        JSONArray jsonArray = new JSONArray();

        for (WellBeingEntry entry : entries) {
            jsonArray.put(entry.toJson());
        }

        return jsonArray;
    }
}