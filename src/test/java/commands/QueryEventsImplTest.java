package commands;

import org.junit.jupiter.api.Test;

import model.MockCalendarModel;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Unit tests for the {@link QueryEventsImpl} command.
 */
class QueryEventsImplTest {

  /**
   * Tests that querying events on a specific date causes the model
   * to receive the correct date for lookup.
   */
  @Test
  void testExecutePrintsEventsOnDate() {
    MockCalendarModel model = new MockCalendarModel();
    model.eventsToReturn = Collections.emptyList();
    LocalDate date = LocalDate.of(2025, 6, 12);

    new QueryEventsImpl(date).execute(model);

    assertEquals(date, model.getEventsOnDate);
  }

  /**
   * Tests that querying events over a range of time correctly passes
   * both start and end timestamps to the model.
   */
  @Test
  void testExecutePrintsEventsInRange() {
    MockCalendarModel model = new MockCalendarModel();
    model.eventsToReturn = Collections.emptyList();
    LocalDateTime start = LocalDateTime.of(2025, 6, 10, 9, 0);
    LocalDateTime end = LocalDateTime.of(2025, 6, 10, 17, 0);

    new QueryEventsImpl(start, end).execute(model);

    assertEquals(start, model.getRangeStart);
    assertEquals(end, model.getRangeEnd);
  }
}
