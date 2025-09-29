package commands;

import org.junit.jupiter.api.Test;

import model.MockCalendarModel;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Unit test for the {@link EditEventImpl} command.
 */
class EditEventImplTest {

  /**
   * Tests that executing the edit command correctly updates the subject
   * of an existing event in the mock calendar model.
   */
  @Test
  void testExecuteEditsEvent() {
    MockCalendarModel model = new MockCalendarModel();
    LocalDateTime time = LocalDateTime.of(2025, 6, 12, 15, 0);

    Command cmd = new EditEventImpl("event", "subject", "Meeting",
            time, "New Subject");
    cmd.execute(model);

    assertEquals("New Subject", model.editedEvents.get("subject"));
  }
}
