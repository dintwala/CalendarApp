package commands;

import org.junit.jupiter.api.Test;

import model.MockCalendarModel;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Unit tests for the {@link ShowStatusImpl} command.
 */
class ShowStatusImplTest {

  /**
   * Verifies that when the model reports the user is busy at the given time,
   * the command prints the appropriate "You are busy" message.
   */
  @Test
  void testExecuteWhenBusy() {
    MockCalendarModel model = new MockCalendarModel();
    model.busyResponse = true;
    LocalDateTime time = LocalDateTime.of(2025, 6, 12, 14, 0);

    ByteArrayOutputStream out = new ByteArrayOutputStream();
    System.setOut(new PrintStream(out));

    new ShowStatusImpl(time).execute(model);

    assertTrue(out.toString().contains("You are busy"));
  }

  /**
   * Verifies that when the model reports the user is free at the given time,
   * the command prints the appropriate "You are free" message.
   */
  @Test
  void testExecuteWhenFree() {
    MockCalendarModel model = new MockCalendarModel();
    model.busyResponse = false;
    LocalDateTime time = LocalDateTime.of(2025, 6, 12, 14, 0);

    ByteArrayOutputStream out = new ByteArrayOutputStream();
    System.setOut(new PrintStream(out));

    new ShowStatusImpl(time).execute(model);

    assertTrue(out.toString().contains("You are free"));
  }
}
