package view;

import controller.GUIController;
import model.MockCalendarModel;
import commands.CreateEventImpl;
import commands.CreateEventSeriesImpl;
import model.Calendar;
import model.Event;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.*;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the GUIController class using a mock model.
 */
public class GUIControllerTest {
  private MockCalendarModel mockModel;
  private GUIController controller;

  /**
   * Sets up a fresh mock model and controller before each test.
   */
  @BeforeEach
  public void setup() {
    mockModel = new MockCalendarModel();
    controller = new GUIController(mockModel);
  }

  /**
   * Tests creating a calendar with a valid timezone.
   */
  @Test
  public void testCreateCalendarValid() {
    controller.createCalendar("Work", "UTC");
    assertEquals(1, mockModel.createdCalendars.size());
    assertEquals("Work", mockModel.createdCalendars.get(0).getName());
    assertEquals(ZoneId.of("UTC"), mockModel.createdCalendars.get(0).getTimeZone());
  }

  /**
   * Tests creating a calendar with an invalid timezone throws an exception.
   */
  @Test
  public void testCreateCalendarInvalidZoneThrows() {
    assertThrows(IllegalArgumentException.class, () -> {
      controller.createCalendar("InvalidZone", "Fake/Zone");
    });
  }

  /**
   * Tests editing the name of a calendar.
   */
  @Test
  public void testEditCalendarName() {
    controller.editCalendarName("Old", "New");
    assertTrue(mockModel.calendarNames.contains("Edit: Old -> New"));
  }

  /**
   * Tests setting the current calendar.
   */
  @Test
  public void testSetCurrentCalendar() {
    controller.setCurrentCalendar("Work");
    assertEquals("Work", mockModel.currentCalendarName);
  }

  /**
   * Tests retrieving the timezone of a calendar.
   */
  @Test
  public void testGetTimeZone() {
    mockModel.getTimeZoneValue = "America/New_York";
    assertEquals("America/New_York", controller.getTimeZone("Work"));
  }

  /**
   * Tests editing the timezone of a calendar.
   */
  @Test
  public void testEditTimeZone() {
    controller.editTimeZone("Europe/London", "Work");
    assertTrue(mockModel.timeZoneEditedCalendars.contains("Work:Europe/London"));
  }

  /**
   * Tests setting an active calendar.
   */
  @Test
  public void testSetActiveCalendar() {
    controller.setActiveCalendar("Personal");
    assertTrue(mockModel.activeCalendars.contains("Personal"));
  }

  /**
   * Tests creating an event via the controller.
   */
  @Test
  public void testCreateEvent() {
    LocalDateTime start = LocalDateTime.of(2024, 12, 1, 10, 0);
    LocalDateTime end = LocalDateTime.of(2024, 12, 1, 11, 0);
    CreateEventImpl cmd = new CreateEventImpl("Meeting", start, end, "Office", "Discuss plans", "Busy");

    controller.createEvent(cmd);

    assertEquals(1, mockModel.createdEvents.size());
    assertEquals("Meeting", mockModel.createdEvents.get(0).getSubject());
  }

  /**
   * Tests editing an event's property.
   */
  @Test
  public void testEditEvent() {
    LocalDateTime start = LocalDateTime.of(2024, 12, 1, 10, 0);
    controller.editEvent("single", "subject", "Meeting", start, "New Title");
    assertEquals("New Title", mockModel.editedEvents.get("subject"));
  }

  /**
   * Tests retrieving events for a specific date.
   */
  @Test
  public void testGetEventsOn() {
    LocalDate date = LocalDate.of(2024, 12, 25);
    controller.getEventsOn(date);
    assertEquals(date, mockModel.getEventsOnDate);
  }

  /**
   * Tests retrieving events in a date-time range.
   */
  @Test
  public void testGetEventsInRange() {
    LocalDateTime from = LocalDateTime.of(2024, 12, 1, 0, 0);
    LocalDateTime to = LocalDateTime.of(2024, 12, 31, 23, 59);
    controller.getEventsInRange(from, to);
    assertEquals(from, mockModel.getRangeStart);
    assertEquals(to, mockModel.getRangeEnd);
  }

  /**
   * Tests checking if a time is busy when the model is set to return true.
   */
  @Test
  public void testIsBusyTrue() {
    mockModel.busyResponse = true;
    boolean result = controller.isBusy(LocalDateTime.of(2024, 12, 1, 12, 0));
    assertTrue(result);
    assertEquals(LocalDateTime.of(2024, 12, 1, 12, 0), mockModel.isBusyQueryTime);
  }

  /**
   * Tests checking if a time is busy when the model is set to return false.
   */
  @Test
  public void testIsBusyFalse() {
    mockModel.busyResponse = false;
    boolean result = controller.isBusy(LocalDateTime.of(2024, 12, 1, 12, 0));
    assertFalse(result);
  }

  /**
   * Tests retrieving calendar names.
   */
  @Test
  public void testGetCalendarNames() {
    List<String> names = controller.getCalendarNames();
    assertEquals(List.of(), names);
  }
}
