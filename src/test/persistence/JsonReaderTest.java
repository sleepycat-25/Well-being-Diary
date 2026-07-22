package persistence;

import model.WellBeingDiary;
import model.WellBeingEntry;

import org.junit.jupiter.api.Test;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

// code adapted from: 
// https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo.git 

@ExcludeFromJacocoGeneratedReport
public class JsonReaderTest {

    @Test
    void testReaderNonExistentFile() {
        JsonReader reader = new JsonReader("./data/noSuchFile.json");
        try {
            WellBeingDiary diary = reader.read();
            fail("IOException expected");
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    void testReaderEmptyDiary() {
        JsonReader reader = new JsonReader("./data/testReaderWellBeingDiary.json");
        try {
            WellBeingDiary diary = reader.read();
            assertEquals(0, diary.getEntries().size());
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }

    @Test
    void testReaderGeneralDiary() {
        JsonReader reader = new JsonReader("./data/testReaderGeneralWellBeingDiary.json");
        try {
            WellBeingDiary diary = reader.read();
            List<WellBeingEntry> entries = diary.getEntries();
            assertEquals(2, entries.size());
            checkFirstEntry(entries.get(0));
            
            checkSecondEntry(entries.get(1));
            
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }

    @Test
    void testReaderInvalidStateWellBeingDiary() {
        JsonReader reader = new JsonReader("./data/testReaderInvalidStateWellBeingDiary.json");
        try {
            reader.read();
            fail("Couldn't read from file");
        } catch (IOException e) {
            // expected
        }
    }

    private void checkFirstEntry(WellBeingEntry firstEntry) {
        assertEquals(8, firstEntry.getMentalState());
        assertEquals(7, firstEntry.getPhysicalState());
        assertEquals(6, firstEntry.getSleepDuration());
        assertEquals("I finished all my work", firstEntry.getHappinessResponse());
        assertEquals("I still miss my mom", firstEntry.getSadnessResponse());
        assertEquals("I have a midterm tomorrow", firstEntry.getAnxietyResponse());
        assertEquals("Took me so long to fall asleep last night", firstEntry.getPersonalNote());
    }

    private void checkSecondEntry(WellBeingEntry secondEntry) {
        assertEquals(10, secondEntry.getMentalState());
        assertEquals(10, secondEntry.getPhysicalState());
        assertEquals(11, secondEntry.getSleepDuration());
        assertEquals("I finished my midterm", secondEntry.getHappinessResponse());
        assertEquals("I'm a bit homesick", secondEntry.getSadnessResponse());
        assertEquals("My project is due in 3 days", secondEntry.getAnxietyResponse());
        assertEquals("I feel so fresh after sleeping for 11 hours!", secondEntry.getPersonalNote());
    }

}
