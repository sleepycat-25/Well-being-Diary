package model;

import static org.junit.Assert.assertEquals;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;
import model.exceptions.InvalidStateExceptions;

@ExcludeFromJacocoGeneratedReport
public class WellBeingDiaryTest {

    WellBeingDiary diary;
    WellBeingEntry entry1;
    WellBeingEntry entry2;

    @BeforeEach
    void runBefore() {
        diary = new WellBeingDiary();
        entry1 = new WellBeingEntry();
        entry2 = new WellBeingEntry();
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
    void testDeleteWhenNoEntry() {
        assertEquals(0, diary.getEntries().size());
        diary.deleteEntry(entry1);
        assertEquals(0, diary.getEntries().size());
    }

    @Test
    void testDeleteUnexistingEntry() {
        diary.addEntry(entry1);
        assertEquals(1, diary.getEntries().size());

        diary.deleteEntry(entry2);
        assertEquals(1, diary.getEntries().size());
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

    @Test
    void testGetLowestMentalStateWhenEmpty() {
        assertNull(diary.getEntryWithLowestMentalState());
    }

    @Test
    void testGetLowestMentalStateOneEntry() {
        try {
            entry1.setMentalState(2);
            diary.addEntry(entry1);
        } catch (InvalidStateExceptions e) {
            fail();
        }

        assertEquals(entry1, diary.getEntryWithLowestMentalState());
    }

    @Test
    void testGetLowestMentalStateTwoEntriesDifferent() {
        try {
            entry1.setMentalState(2);
            entry2.setMentalState(1);
            diary.addEntry(entry1);
            diary.addEntry(entry2);
        } catch (InvalidStateExceptions e) {
            fail();
        }

        assertEquals(entry2, diary.getEntryWithLowestMentalState());
    }

    @Test
    void testGetLowestMentalStateTwoEntriesSame() {
        try {
            entry1.setMentalState(2);
            entry2.setMentalState(2);
            diary.addEntry(entry1);
            diary.addEntry(entry2);
        } catch (InvalidStateExceptions e) {
            fail();
        }

        assertEquals(entry1, diary.getEntryWithLowestMentalState());
    }

    @Test
    void testGetLowestMentalStateTwoEntriesSameFail() {
        try {
            entry1.setMentalState(-1);
            entry2.setMentalState(2);
            diary.addEntry(entry1);
            diary.addEntry(entry2);
            fail();
        } catch (InvalidStateExceptions e) {
            // expected
        }
    }
}
