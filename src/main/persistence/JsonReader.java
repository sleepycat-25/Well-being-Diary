package persistence;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.stream.Stream;

import model.WellBeingDiary;
import model.WellBeingEntry;

import org.json.*;

// code adapted from:
// https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo.git

// some research done along the way:
// https://www.w3schools.com/JAVA/ref_string_valueof.asp

// Represents a reader that reads WellBeingDiary from JSON data stored in file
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
        return parseDiary(jsonObject);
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
    private WellBeingDiary parseDiary(JSONObject jsonObject) {
        WellBeingDiary diary = new WellBeingDiary();
        addEntries(diary, jsonObject);
        return diary;
    }

    // MODIFIES: diary
    // EFFECTS: parses well-being entries from JSON object and adds them to well-being diary
    private void addEntries(WellBeingDiary diary, JSONObject jsonObject) {
        JSONArray jsonArray = jsonObject.getJSONArray("entries");
        for (Object json : jsonArray) {
            JSONObject nextEntry = (JSONObject) json;
            addEntry(diary, nextEntry);
        }
    }

    // MODIFIES: diary
    // EFFECTS: parses well-being entry from JSON object and adds it to diary
    private void addEntry(WellBeingDiary diary, JSONObject jsonObject) {
        // Category category = Category.valueOf(jsonObject.getString("category"));
        WellBeingEntry entry = new WellBeingEntry();

        entry.setMentalState(jsonObject.getInt("Mental state"));
        entry.setPhysicalState(jsonObject.getInt("Physical state"));
        entry.setSleepDuration(jsonObject.getInt("Sleep duration"));
        entry.addHappinessResponse(jsonObject.getString("Reason to feel happy"));
        entry.addSadnessResponse(jsonObject.getString("Reason to feel sad"));
        entry.addAnxietyResponse(jsonObject.getString("Reason to feel anxious"));

        diary.addEntry(entry);
    }


}
