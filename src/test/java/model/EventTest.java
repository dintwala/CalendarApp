package model;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the {@link Event} class.
 */
public class EventTest {

  /**
   * Verifies that the getters and setters of the {@link Event} class correctly
   * return and update values for subject, location, description, and status.
   */
  @Test
  public void testEventGetters() {
    Event event = new Event.Builder("Subject",
            LocalDateTime.now(),
            LocalDateTime.now().plusHours(1))
            .location("Location")
            .description("Description")
            .status("public")
            .build();

    assertEquals("Subject", event.getSubject());
    assertEquals("Location", event.getLocation());
    assertEquals("Description", event.getDescription());
    assertEquals("public", event.getStatus());
  }


  /**
   * Checks that two events with the same data are considered equal,
   * and that their hash codes match.
   */
  @Test
  public void testEqualsAndHashCode() {
    LocalDateTime start = LocalDateTime.of(2025, 6, 5, 10, 0);
    LocalDateTime end = start.plusHours(1);
    Event e1 = new Event.Builder("Meeting", start, end)
            .location("Room A")
            .description("Discuss")
            .status("public")
            .build();

    Event e2 = new Event.Builder("Meeting", start, end)
            .location("Room A")
            .description("Discuss")
            .status("public")
            .build();

    assertEquals(e1, e2);
    assertEquals(e1.hashCode(), e2.hashCode());
  }

  /**
   * Ensures that the string representation of an event includes
   * relevant information, even if some fields (like location) are null.
   */
  @Test
  public void testToString() {
    Event event = new Event.Builder(
            "Lunch",
            LocalDateTime.of(2025, 6, 5, 12, 0),
            LocalDateTime.of(2025, 6, 5, 13, 0))
            .description("Casual")
            .status("scheduled")
            .build();

    String output = event.toString();
    assertTrue(output.contains("Lunch"));
    assertTrue(output.contains("scheduled"));
    assertTrue(output.contains("No Location"));
  }

}
