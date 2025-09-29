package commands;

import model.MockCalendarModel;
import model.Event;
import org.junit.jupiter.api.Test;

import java.time.ZoneId;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit test for {@link CreateCalendarImpl}.
 */
public class CreateCalendarImplTest {

  /**
   * Tests that execute() correctly calls createCalendar on the model.
   */
  @Test
  public void testExecuteCreatesCalendarWithTimeZone() {
    MockCalendarModel model = new MockCalendarModel();
    ArrayList<Event> events = new ArrayList<>();
    ZoneId zone = ZoneId.of("Europe/London");
    CreateCalendarImpl cmd = new CreateCalendarImpl("HolidayCal", events, zone);

    cmd.execute(model);

    assertEquals(1, model.createdCalendars.size());
    var calendar = model.createdCalendars.get(0);
    assertEquals("HolidayCal", calendar.getName());
    assertEquals(zone, calendar.getTimeZone());
  }
}
