package commands;

import model.MockCalendarModel;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit test for {@link UseCalendarImpl}.
 */
public class UseCalendarImplTest {

  /**
   * Tests that execute() correctly sets the active calendar.
   */
  @Test
  public void testExecuteSetsActiveCalendar() {
    MockCalendarModel model = new MockCalendarModel();
    UseCalendarImpl cmd = new UseCalendarImpl("MainCalendar");

    cmd.execute(model);

    assertEquals("MainCalendar", model.currentCalendarName);
  }
}
