package commands;

import model.MockCalendarModel;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit test for {@link EditCalendarTimeZoneImpl}.
 */
public class EditCalendarTimeZoneImplTest {

  /**
   * Tests that execute() correctly updates the timezone of a calendar.
   */
  @Test
  public void testExecuteEditsTimeZone() {
    MockCalendarModel model = new MockCalendarModel();
    EditCalendarTimeZoneImpl cmd = new EditCalendarTimeZoneImpl("WorkCal", "Asia/Tokyo");

    cmd.execute(model);

    assertEquals("WorkCal", model.getCalendar("WorkCal").getName());
    assertEquals("Asia/Tokyo", model.getTimeZone("WorkCal"));
  }
}
