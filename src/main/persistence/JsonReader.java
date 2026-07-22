package persistence;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.stream.Stream;

import model.WellBeingDiary;
import model.WellBeingEntry;
import model.Exceptions.InvalidStateExceptions; 

import org.json.*;

// code adapted from:
// https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo.git

// some research done along the way:
// https://www.w3schools.com/JAVA/ref_string_valueof.asp
// https://stackoverflow.com/questions/13216148/what-throws-an-ioexception-in-java 

// Represents a reader that reads WellBeingDiary from JSON data stored in file, and 
// turns them back into Java objects
public class JsonReader {

    private String source;

    // EFFECTS: constructs reader to read from source file
    public JsonReader(String source) {
        this.source = source;
    }

    // EFFECTS: reads well-being diary from file and returns it;
    // throws IOException if an error occurs reading data from file
    public WellBeingDiary read() throws IOException {
        String jsonData = readFile(source);
        JSONObject jsonObject = new JSONObject(jsonData);
        try {
            return parseDiary(jsonObject);
        } catch (InvalidStateExceptions e) {
            throw new IOException("Invalid data in diary");
            // note: this treats invalid saved data (mental/physical states) caught by 
            //       InvalidStateExceptions as a file reading error
        }
    }

    // EFFECTS: reads source file as string and returns it
    private String readFile(String source) throws IOException {
        StringBuilder contentBuilder = new StringBuilder();

        try (Stream<String> stream = Files.lines(Paths.get(source), StandardCharsets.UTF_8)) {
            stream.forEach(s -> contentBuilder.append(s));
        }

        return contentBuilder.toString();
    }

    // EFFECTS: parses well-being diary from JSON object and returns it
    private WellBeingDiary parseDiary(JSONObject jsonObject) throws InvalidStateExceptions {
        WellBeingDiary diary = new WellBeingDiary();
        addEntries(diary, jsonObject);
        return diary;
    }

    // MODIFIES: diary
    // EFFECTS: parses well-being entries from JSON object and adds them to well-being diary
    private void addEntries(WellBeingDiary diary, JSONObject jsonObject) throws InvalidStateExceptions {
        JSONArray jsonArray = jsonObject.getJSONArray("entries");
        for (Object json : jsonArray) {
            JSONObject nextEntry = (JSONObject) json;
            addEntry(diary, nextEntry);
        }
    }

    // MODIFIES: diary
    // EFFECTS: parses well-being entry from JSON object and adds it to diary
    private void addEntry(WellBeingDiary diary, JSONObject jsonObject) throws InvalidStateExceptions {
        LocalDate date = LocalDate.parse(jsonObject.getString("date"));
        WellBeingEntry entry = new WellBeingEntry(date);

        entry.setMentalState(jsonObject.getInt("mentalState"));
        entry.setPhysicalState(jsonObject.getInt("physicalState"));
        entry.setSleepDuration(jsonObject.getInt("sleepDuration"));
        entry.addHappinessResponse(jsonObject.getString("happinessResponse"));
        entry.addSadnessResponse(jsonObject.getString("sadnessResponse"));
        entry.addAnxietyResponse(jsonObject.getString("anxietyResponse"));
        entry.addPersonalNote(jsonObject.getString("personalNote"));

        diary.addEntry(entry);
    }


}
