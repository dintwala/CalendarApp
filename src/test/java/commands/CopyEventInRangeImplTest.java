package commands;

import model.MockCalendarModel;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit test for {@link CopyEventInRangeImpl}.
 */
public class CopyEventInRangeImplTest {

  /**
   * Tests that execute() correctly calls copyEventsInRange on the model.
   */
  @Test
  public void testExecuteCopiesEventsInRangeCorrectly() {
    MockCalendarModel model = new MockCalendarModel();
    LocalDate from = LocalDate.of(2025, 6, 1);
    LocalDate to = LocalDate.of(2025, 6, 3);
    LocalDate newStart = LocalDate.of(2025, 7, 1);
    CopyEventInRangeImpl cmd = new CopyEventInRangeImpl("WorkCal", from, to, newStart);

    cmd.execute(model);

    assertEquals(1, model.copiedRanges.size());
    var record = model.copiedRanges.get(0);
    assertEquals("WorkCal", record.toCalendar);
    assertEquals(from, record.from);
    assertEquals(to, record.to);
    assertEquals(newStart, record.newStart);
  }
}
