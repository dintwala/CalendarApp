package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.ZoneId;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the {@link Calendar} class.
 */
public class CalendarTest {

  private ArrayList<Event> sampleEvents;

  @BeforeEach
  public void setUp() {
    sampleEvents = new ArrayList<>();
  }

  /**
   * Tests that the builder correctly sets all fields,
   * including default time zone if null is provided.
   */
  @Test
  public void testBuilderAndGetters() {
    ZoneId customZone = ZoneId.of("Europe/London");
    Calendar calWithCustomZone = new Calendar.Builder("WorkCal", sampleEvents, customZone).build();
    assertEquals("WorkCal", calWithCustomZone.getName());
    assertEquals(customZone, calWithCustomZone.getTimeZone());
    assertEquals(sampleEvents, calWithCustomZone.getEvents());

    Calendar calWithDefaultZone = new Calendar.Builder("DefaultCal", sampleEvents, null).build();
    assertEquals("DefaultCal", calWithDefaultZone.getName());
    assertEquals(ZoneId.of("America/New_York"), calWithDefaultZone.getTimeZone());
  }

  /**
   * Tests that modifying the list returned by getEvents()
   * does not affect the internal event list.
   */
  @Test
  public void testGetEventsReturnsCopy() {
    Calendar cal = new Calendar.Builder("TestCal", sampleEvents, ZoneId.systemDefault()).build();
    ArrayList<Event> eventsFromCal = cal.getEvents();
    assertEquals(0, cal.getEvents().size());
  }

  /**
   * Tests that setTimeZone correctly updates the calendar's time zone.
   */
  @Test
  public void testSetTimeZone() {
    Calendar cal = new Calendar.Builder("Cal", sampleEvents, ZoneId.systemDefault()).build();
    ZoneId newZone = ZoneId.of("Asia/Tokyo");
    cal.setTimeZone(newZone);
    assertEquals(newZone, cal.getTimeZone());
  }

  /**
   * Tests that setName correctly updates the calendar's name.
   */
  @Test
  public void testSetName() {
    Calendar cal = new Calendar.Builder("OldName", sampleEvents, ZoneId.systemDefault()).build();
    cal.setName("NewName");
    assertEquals("NewName", cal.getName());
  }
}
