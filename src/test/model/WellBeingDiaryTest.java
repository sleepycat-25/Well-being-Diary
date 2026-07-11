package model;

import static org.junit.Assert.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class WellBeingDiaryTest {

    WellBeingDiary diary;
    WellBeingEntry entry1;
    
    @BeforeEach
    void runBefore() {
        diary = new WellBeingDiary();
        entry1 = new WellBeingEntry();

    }

    @Test
    void testAddEntry() {
        diary.addEntry(entry1);
        assertEquals(1, diary.getEntries().size());
        assertTrue(diary.getEntries().contains(entry1));
    }

    @Test
    void testDeleteEntry() {
        diary.addEntry(entry1);
        assertEquals(1, diary.getEntries().size());
        assertTrue(diary.getEntries().contains(entry1));

        diary.deleteEntry(entry1);
        assertEquals(0, diary.getEntries().size());
        assertFalse(diary.getEntries().contains(entry1));
    }

    @Test
    void testDeleteEntryTwice() {
        diary.addEntry(entry1);
        assertEquals(1, diary.getEntries().size());
        assertTrue(diary.getEntries().contains(entry1));

        diary.deleteEntry(entry1);
        assertEquals(0, diary.getEntries().size());
        assertFalse(diary.getEntries().contains(entry1));
    }
}
