package model;

import org.junit.jupiter.api.Test;

import java.time.*;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit test for the {@link EventSeries} class.
 */
public class EventSeriesTest {

  /**
   * Verifies that an {@link EventSeries} generates the expected number of events,
   * and that all events fall on the specified days of the week.
   */
  @Test
  public void testEventSeriesCreatesCorrectCount() {
    LocalDateTime start = LocalDateTime.of(2025, 6, 2, 9, 0); // Monday
    LocalDateTime end = start.plusHours(1);
    Event prototype = new Event.Builder("Yoga", start, end)
            .location("Studio")
            .description("Stretch")
            .status("public")
            .build();


    List<DayOfWeek> days = List.of(DayOfWeek.MONDAY, DayOfWeek.WEDNESDAY);
    EventSeries series = new EventSeries(prototype, days, 4);

    List<Event> events = series.getEvents();
    assertEquals(4, events.size());
    for (Event e : events) {
      assertTrue(days.contains(e.getStart().getDayOfWeek()));
    }
  }
}
