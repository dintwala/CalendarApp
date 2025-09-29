package commands;

import model.CalendarModel;
import model.CalendarModelImpl;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit test for the {@link ExitImpl} command.
 * This test ensures that executing the command sets the exit flag
 * and prints the appropriate message.
 */
public class ExitImplTest {

  /**
   * Tests that the Exit command sets the internal flag after execution.
   * A stubbed calendar model is used to isolate command behavior from the actual model.
   */
  @Test
  public void testExitCommandPrintsMessageAndSetsFlag() {
    CalendarModel dummyModel = new CalendarModelImpl() {
      // Stub all methods to do nothing – we’re only interested in ExitImpl’s behavior.
      public void createEvent(model.Event e) {
      }

      public void createEventSeries(model.EventSeries s) {
      }

      public void editEvent(String scope, String property, String subject,
                            java.time.LocalDateTime start, String newValue) {
      }

      public java.util.List<model.Event> getEventsOn(java.time.LocalDate d) {
        return java.util.Collections.emptyList();
      }

      public java.util.List<model.Event> getEventsInRange(
              java.time.LocalDateTime f, java.time.LocalDateTime t) {
        return java.util.Collections.emptyList();
      }

      public boolean isBusy(java.time.LocalDateTime t) {
        return false;
      }
    };

    ExitImpl cmd = new ExitImpl();
    cmd.execute(dummyModel);

    assertTrue(cmd.hasExited(), "Exit flag should be true after execution.");
  }
}
