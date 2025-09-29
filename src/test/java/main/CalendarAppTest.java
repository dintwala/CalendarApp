package main;

import org.junit.jupiter.api.*;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the {@link CalendarApp} class.
 */
public class CalendarAppTest {

  private final PrintStream originalOut = System.out;
  private final PrintStream originalErr = System.err;
  private ByteArrayOutputStream outContent;
  private ByteArrayOutputStream errContent;

  /**
   * Redirects system output and error streams before each test
   * so that printed messages can be captured and verified.
   */
  @BeforeEach
  public void setUp() {
    outContent = new ByteArrayOutputStream();
    errContent = new ByteArrayOutputStream();
    System.setOut(new PrintStream(outContent));
    System.setErr(new PrintStream(errContent));
  }

  /**
   * Verifies that running the app without any arguments prints a usage message.
   */
  @Test
  public void testMissingArguments() {
    CalendarApp.main(new String[]{});
    assertTrue(errContent.toString().contains("Usage: java CalendarApp --mode"));
  }

  /**
   * Checks that an unknown mode value results in an appropriate error message.
   */
  @Test
  public void testInvalidMode() {
    CalendarApp.main(new String[]{"--mode", "invalid"});
    assertTrue(errContent.toString().contains("Unknown mode: invalid"));
  }

  /**
   * Ensures that the app complains when no file is provided in headless mode.
   */
  @Test
  public void testHeadlessModeMissingFileArg() {
    CalendarApp.main(new String[]{"--mode", "headless"});
    assertTrue(errContent.toString().contains("Missing file argument for headless mode"));
  }

  /**
   * Confirms the app reports a file-not-found error when the given file doesn't exist.
   */
  @Test
  public void testHeadlessModeFileNotFound() {
    CalendarApp.main(new String[]{"--mode", "headless", "nonexistent.txt"});
    assertTrue(errContent.toString().contains("Error: File not found"));
  }

  /**
   * Validates that an input file missing the "exit" command triggers an error in headless mode.
   */
  @Test
  public void testHeadlessModeWithoutExitCommand() throws IOException {
    Path tempFile = Files.createTempFile("calendar_test", ".txt");
    Files.write(tempFile, """
            create-event subject=Meeting start=2025-06-05T10:00 end=2025-06-05T11:00 location=Office description=DiscussRoadmap status=public
            """.getBytes());

    CalendarApp.main(new String[]{"--mode", "headless", tempFile.toString()});

    String output = errContent.toString();
    assertTrue(output.contains("Error: No 'exit' command found in headless mode input."));
  }

  /**
   * Ensures that a proper sequence ending with "exit" does not trigger an error in headless mode.
   */
  @Test
  public void testHeadlessModeWithExitCommand() throws IOException {
    Path tempFile = Files.createTempFile("calendar_test", ".txt");
    Files.write(tempFile, """
            create-event subject=Meeting start=2025-06-05T10:00 end=2025-06-05T11:00 location=Office description=DiscussRoadmap status=public
            exit
            """.getBytes());

    CalendarApp.main(new String[]{"--mode", "headless", tempFile.toString()});

    String stderr = errContent.toString();
    assertFalse(stderr.contains("No 'exit' command"));
  }
}
