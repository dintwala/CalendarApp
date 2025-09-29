package commands;

import model.Event;
import model.MockCalendarModel;
import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Unit test for the {@link CreateEventImpl} command.
 */
class CreateEventImplTest {

  /**
   * Tests that executing the {@link CreateEventImpl} command
   * adds the specified event to the model.
   */
  @Test
  void testExecuteCreatesEvent() {
    MockCalendarModel model = new MockCalendarModel();
    LocalDateTime start = LocalDateTime.of(2025, 6, 10, 10, 0);
    LocalDateTime end = LocalDateTime.of(2025, 6, 10, 11, 0);

    Command cmd = new CreateEventImpl(
            "Meeting", start, end,
            "", "", "scheduled"
    );
    cmd.execute(model);

    assertEquals(1, model.createdEvents.size(), "Expected one event to be created");

    Event created = model.createdEvents.getFirst();
    assertEquals("Meeting", created.getSubject());
    assertEquals(start, created.getStart());
    assertEquals(end, created.getEnd());
    assertEquals("", created.getLocation());
    assertEquals("", created.getDescription());
    assertEquals("scheduled", created.getStatus());
  }
}
