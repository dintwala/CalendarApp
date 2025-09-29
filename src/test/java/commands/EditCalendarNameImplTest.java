package commands;

import model.MockCalendarModel;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit test for {@link EditCalendarNameImpl}.
 */
public class EditCalendarNameImplTest {

  /**
   * Tests that execute() correctly updates the calendar name.
   */
  @Test
  public void testExecuteEditsCalendarName() {
    MockCalendarModel model = new MockCalendarModel();
    EditCalendarNameImpl cmd = new EditCalendarNameImpl("OldCal", "NewCal");

    cmd.execute(model);

    assertEquals("OldCal", model.getCalendar("OldCal").getName());
    assertEquals("NewCal", model.getCalendar("NewCal").getName());
  }
}
