package commands;

import model.MockCalendarModel;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit test for {@link CopyEventsOnDateImpl}.
 */
public class CopyEventsOnDateImplTest {

  /**
   * Tests that execute() correctly calls copyEventsOnDate on the model.
   */
  @Test
  public void testExecuteCopiesEventsOnDateCorrectly() {
    MockCalendarModel model = new MockCalendarModel();
    LocalDate source = LocalDate.of(2025, 6, 5);
    LocalDate target = LocalDate.of(2025, 6, 10);
    CopyEventsOnDateImpl cmd = new CopyEventsOnDateImpl("WorkCal", source, target);

    cmd.execute(model);

    assertEquals(1, model.copiedDates.size());
    var record = model.copiedDates.get(0);
    assertEquals("WorkCal", record.toCalendar);
    assertEquals(source, record.sourceDate);
    assertEquals(target, record.targetDate);

  }
}
