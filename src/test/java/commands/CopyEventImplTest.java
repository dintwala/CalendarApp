package commands;

import model.MockCalendarModel;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit test for {@link CopyEventImpl}.
 */
public class CopyEventImplTest {

  /**
   * Tests that execute() correctly calls copyEvent on the model.
   */
  @Test
  public void testExecuteCopiesEventCorrectly() {
    MockCalendarModel model = new MockCalendarModel();
    LocalDateTime original = LocalDateTime.of(2025, 6, 1, 12, 0);
    LocalDateTime target = LocalDateTime.of(2025, 6, 2, 14, 0);
    CopyEventImpl cmd = new CopyEventImpl("WorkCal", "Meeting", original, target);

    cmd.execute(model);

    assertEquals(1, model.copiedEvents.size());
    var record = model.copiedEvents.get(0);
    assertEquals("WorkCal", record.toCalendar);
    assertEquals("Meeting", record.subject);
    assertEquals(original, record.originalStart);
    assertEquals(target, record.newStart);
  }
}
