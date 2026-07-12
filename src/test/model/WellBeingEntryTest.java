package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class WellBeingEntryTest {

    WellBeingEntry entry;

    @BeforeEach
    void runBefore() {
        entry = new WellBeingEntry();
    }

    @Test
    void testDate() {
        assertEquals(LocalDate.now(), entry.getDate());
    }

    @Test
    void testSetMentalState() {
        entry.setMentalState(6);
        assertEquals(6, entry.getMentalState());
    }

    @Test
    void testPhysicalState() {
        entry.setPhysicalState(5);
        assertEquals(5, entry.getPhysicalState());
    }

    @Test
    void testSetSleepDuration() {
        entry.setSleepDuration(4);
        assertEquals(4, entry.getSleepDuration());
    }

    @Test
    void testAddHappinessResponse() {
        entry.addHappinessResponse("I'm happy that I'm alive");
        assertEquals("I'm happy that I'm alive", entry.getHappinessResponse());
    }

    @Test
    void testAddSadnessResponse() {
        entry.addSadnessResponse("I miss my mom, I'm homesick");
        assertEquals("I miss my mom, I'm homesick", entry.getSadnessResponse());
    }

    @Test
    void testAddAnxietyResponse() {
        entry.addAnxietyResponse("I don't know how I'm gonna do everything tomorrow");
        assertEquals("I don't know how I'm gonna do everything tomorrow", entry.getAnxietyResponse());
    }

    @Test
    void testAddPersonalNote() {
        entry.addPersonalNote("My whole entire body hurts, and I need my mommy :(");
        assertEquals("My whole entire body hurts, and I need my mommy :(", entry.getPersonalNote());
    }

}
