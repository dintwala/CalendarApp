package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.*;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the {@link CalendarModelImpl} class.
 */
public class CalendarModelImplTest {

  private CalendarModelImpl model;
  private Event event;

  /**
   * Sets up a new calendar model and a sample event before each test.
   */
  @BeforeEach
  public void setUp() {
    model = new CalendarModelImpl();
    event = new Event.Builder(
            "Meeting",
            LocalDateTime.of(2025, 6, 5, 10, 0),
            LocalDateTime.of(2025, 6, 5, 11, 0)
    ).location("Room A")
            .description("Discuss roadmap")
            .status("scheduled")
            .build();
  }


  /**
   * Verifies that a single event can be created and retrieved on its date.
   */
  @Test
  public void testCreateEvent() {
    model.createEvent(event);
    List<Event> result = model.getEventsOn(LocalDate.of(2025, 6, 5));
    assertEquals(1, result.size());
    assertEquals(event, result.get(0));
  }

  /**
   * Checks that creating a recurring event series results in multiple events
   * being added to the calendar.
   */
  @Test
  public void testCreateEventSeries() {
    Event prototype = event;
    List<DayOfWeek> days = List.of(DayOfWeek.MONDAY, DayOfWeek.WEDNESDAY, DayOfWeek.FRIDAY);
    EventSeries series = new EventSeries(prototype, days, 3);

    model.createEventSeries(series);

    List<Event> events = model.getEventsOn(prototype.getStart().toLocalDate());
    assertTrue(model.getEventsInRange(
            prototype.getStart(),
            prototype.getStart().plusDays(7)
    ).size() >= 3);
  }

  /**
   * Ensures that editing a specific event's property updates it as expected.
   */
  @Test
  public void testEditEvent() {
    model.createEvent(event);
    model.editEvent("this", "location", "Meeting", event.getStart(), "Room B");

    List<Event> result = model.getEventsOn(LocalDate.of(2025, 6, 5));
    assertEquals("Room B", result.get(0).getLocation());
  }

  /**
   * Validates that events can be correctly queried within a specified time range.
   */
  @Test
  public void testGetEventsInRange() {
    model.createEvent(event);
    List<Event> result = model.getEventsInRange(
            LocalDateTime.of(2025, 6, 5, 9, 0),
            LocalDateTime.of(2025, 6, 5, 12, 0)
    );
    assertEquals(1, result.size());
    assertEquals(event, result.get(0));
  }

  /**
   * Checks that the model correctly reports whether a user is busy at a given time.
   */
  @Test
  public void testIsBusy() {
    model.createEvent(event);
    assertTrue(model.isBusy(LocalDateTime.of(2025, 6, 5, 10, 30)));
    assertFalse(model.isBusy(LocalDateTime.of(2025, 6, 5, 12, 0)));
  }
}
