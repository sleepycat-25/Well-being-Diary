package persistence;

import model.WellBeingDiary;
import model.WellBeingEntry;
import org.junit.jupiter.api.Test;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@ExcludeFromJacocoGeneratedReport
public class JsonWriterTest {

    @Test
    void testWriterInvalidFile() {
        try {
            JsonWriter writer = new JsonWriter("./data/my\0illegal:fileName.json");
            writer.open();
            fail("IOException was expected");
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    void testWriterEmptyDiary() {
        try {
            WellBeingDiary diary = new WellBeingDiary();
            JsonWriter writer = new JsonWriter("./data/testWriterEmptyDiary.json");
            writer.open();
            writer.write(diary);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterEmptyDiary.json");
            diary = reader.read();
            assertEquals(0, diary.getEntries().size());
        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }

    @Test
    void testWriterGeneralDiary() {
        try {
            WellBeingDiary diary = new WellBeingDiary();
            WellBeingEntry firstEntry = new WellBeingEntry(LocalDate.of(2026, 7, 19));
            firstEntry.setMentalState(8);
            firstEntry.setPhysicalState(8);
            firstEntry.setSleepDuration(7);
            firstEntry.addHappinessResponse("I did well on my midterm");
            firstEntry.addSadnessResponse("I kinda miss my mom");
            firstEntry.addAnxietyResponse("I have another midterm in 3 days");
            firstEntry.addPersonalNote("I'm just happy lowkey");
            diary.addEntry(firstEntry);

            WellBeingEntry secondEntry = new WellBeingEntry(LocalDate.of(2026, 7, 20));
            secondEntry.setMentalState(8);
            secondEntry.setPhysicalState(10);
            secondEntry.setSleepDuration(7);
            secondEntry.addHappinessResponse("I did well on my project");
            secondEntry.addSadnessResponse("I kinda miss my mom");
            secondEntry.addAnxietyResponse("I have another midterm in 3 days");
            secondEntry.addPersonalNote("I'm just happy lowkey cuz I slept for 10 hours I feel amazing");
            diary.addEntry(secondEntry);

            JsonWriter writer = new JsonWriter("./data/testWriterGeneralDiary.json");
            writer.open();
            writer.write(diary);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterGeneralDiary.json");
            diary = reader.read();
            List<WellBeingEntry> entries = diary.getEntries();
            assertEquals(2, entries.size());
            
            WellBeingEntry first = entries.get(0);
            assertEquals(LocalDate.of(2026, 7, 19), first.getDate());
            assertEquals(8, first.getMentalState());
            assertEquals(8, first.getPhysicalState());
            assertEquals(7, first.getSleepDuration());
            assertEquals("I did well on my midterm", first.getHappinessResponse());
            assertEquals("I kinda miss my mom", first.getSadnessResponse());
            assertEquals("I have another midterm in 3 days", first.getAnxietyResponse());
            assertEquals("I'm just happy lowkey", first.getPersonalNote());

            WellBeingEntry second = entries.get(1);
            assertEquals(LocalDate.of(2026, 7, 20), second.getDate());
            assertEquals(8, second.getMentalState());
            assertEquals(10, second.getPhysicalState());
            assertEquals(7, second.getSleepDuration());
            assertEquals("I did well on my project", second.getHappinessResponse());
            assertEquals("I kinda miss my mom", second.getSadnessResponse());
            assertEquals("I have another midterm in 3 days", second.getAnxietyResponse());
            assertEquals("I'm just happy lowkey cuz I slept for 10 hours I feel amazing", second.getPersonalNote());

        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }

}
