package model;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import model.Exceptions.InvalidStateExceptions;

// Sources:
// https://www.w3schools.com/java/java_try_catch.asp 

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
    void testSetMentalStateOne() {
        try {
            entry.setMentalState(1);
        } catch (InvalidStateExceptions e) {
            fail("Exception should not have been thrown");
        }
        assertEquals(1, entry.getMentalState());
    }

    @Test
    void testSetMentalStateTwo() {
        try {
            entry.setMentalState(2);
        } catch (InvalidStateExceptions e) {
            fail("Exception should not have been thrown");
        }
        assertEquals(2, entry.getMentalState());
    }

    @Test
    void testSetMentalStateFive() {
        try {
            entry.setMentalState(5);
        } catch (InvalidStateExceptions e) {
            fail("Exception should not have been thrown");
        }
        assertEquals(5, entry.getMentalState());
    }

    @Test
    void testSetMentalStateTen() {
        try {
            entry.setMentalState(10);
        } catch (InvalidStateExceptions e) {
            fail("Exception should not have been thrown");
        }
        assertEquals(10, entry.getMentalState());
    }

    @Test
    void testSetMentalStateErrorZero() {
        try {
            entry.setMentalState(0);
            fail();
        } catch (InvalidStateExceptions e) {
            System.out.println("Mental state should be from 1 to 10");
        }
    }

    @Test
    void testSetMentalStateErrorNegative() {
        try {
            entry.setMentalState(-1);
            fail();
        } catch (InvalidStateExceptions e) {
            System.out.println("Mental state should be from 1 to 10");
        }
    }

    @Test
    void testSetMentalStateErrorEleven() {
        try {
            entry.setMentalState(11);
            fail();
        } catch (InvalidStateExceptions e) {
            System.out.println("Mental state should be from 1 to 10");
        }
    }

    @Test
    void testPhysicalStateOne() {
        try {
            entry.setPhysicalState(1);
        } catch (InvalidStateExceptions e) {
            fail("Exception should not have been thrown");
        }
    
        assertEquals(1, entry.getPhysicalState());
    }

    @Test
    void testPhysicalStateFive() {
        try {
            entry.setPhysicalState(5);
        } catch (InvalidStateExceptions e) {
            fail("Exception should not have been thrown");
        }
        assertEquals(5, entry.getPhysicalState());
    }

    @Test
    void testPhysicalStateTen() {
        try {
            entry.setPhysicalState(10);
        } catch (InvalidStateExceptions e) {
            fail("Exception should not have been thrown");
        }
        assertEquals(10, entry.getPhysicalState());
    }

     @Test
    void testSetPhysicalStateErrorZero() {
        try {
            entry.setPhysicalState(0);
            fail();
        } catch (InvalidStateExceptions e) {
            // expected
            System.out.println("Physical state should be from 1 to 10");
        }
    }

    @Test
    void testSetPhysicalStateErrorEleven() {
        try {
            entry.setPhysicalState(11);
            fail();
        } catch (InvalidStateExceptions e) {
            System.out.println("Physical state should be from 1 to 10");
        }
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
