package model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;

/**
 * Interface defining operations for managing calendars and events.
 */
public interface CalendarModel {

  /**
   * //TODO
   */
  Calendar getCalendar();
  /**
   * Creates a new calendar in the system.
   *
   * @param c the Calendar to create
   */
  void createCalendar(Calendar c);

  /**
   * Edits the name of an existing calendar.
   *
   * @param calendarName the current name of the calendar
   * @param newName      the new name to assign to the calendar
   */
  void editCalendarName(String calendarName, String newName);

  /**
   * Retrieves a calendar by its name.
   *
   * @param name the name of the calendar to retrieve
   * @return the Calendar with the given name, or null if not found
   */
  Calendar getCalendar(String name);

  /**
   * Sets the current calendar to be used for operations.
   *
   * @param name the name of the calendar to set as current
   */
  void setCurrentCalendar(String name);

  /**
   * Gets the time zone identifier of the specified calendar.
   *
   * @param calendarName the name of the calendar
   * @return the time zone ID string of the calendar
   */
  String getTimeZone(String calendarName);

  /**
   * Edits the time zone of an existing calendar.
   *
   * @param z            the new time zone ID string to set
   * @param calendarName the name of the calendar to update
   */
  void editTimeZone(String z, String calendarName);

  /**
   * Copies a specific event from its original start time to a new start time
   * in another calendar.
   *
   * @param toCalendar    the target calendar name where the event will be copied
   * @param subject       the subject/title of the event to copy
   * @param originalStart the original start date and time of the event
   * @param newStart      the new start date and time for the copied event
   */
  void copyEvent(String toCalendar, String subject, LocalDateTime originalStart, LocalDateTime newStart);

  /**
   * Copies all events from a source date to a target date in the specified calendar.
   *
   * @param toCalendar the calendar to copy events into
   * @param sourceDate the date of the events to copy
   * @param targetDate the date where the events should be copied to
   */
  void copyEventsOnDate(String toCalendar, LocalDate sourceDate, LocalDate targetDate);

  /**
   * Sets the active calendar to be used for subsequent operations.
   *
   * @param calendarName the name of the calendar to activate
   */
  void setActiveCalendar(String calendarName);

  /**
   * Copies all events within a date range to a new start date in the specified calendar.
   *
   * @param toCalendar the target calendar name
   * @param from       the start date of the range to copy events from
   * @param to         the end date of the range to copy events from
   * @param newStart   the new start date for the copied events
   */
  void copyEventsInRange(String toCalendar, LocalDate from, LocalDate to, LocalDate newStart);

  /**
   * Creates a new event in the current calendar.
   *
   * @param e the Event to create
   */
  void createEvent(Event e);

  /**
   * Creates a new series of events in the current calendar.
   *
   * @param series the EventSeries to create
   */
  void createEventSeries(EventSeries series);

  /**
   * Edits a property of an event or series of events.
   *
   * @param scope    the scope of the edit, e.g., "event" or "series"
   * @param property the property to edit (e.g., "location", "status")
   * @param subject  the subject/title of the event(s) to edit
   * @param start    the start date and time of the event to identify it uniquely
   * @param newValue the new value to assign to the specified property
   */
  void editEvent(String scope, String property, String subject, LocalDateTime start, String newValue);

  /**
   * Retrieves all events occurring on a specific date.
   *
   * @param date the date to query events for
   * @return a list of events on the given date
   */
  List<Event> getEventsOn(LocalDate date);

  /**
   * Retrieves all events occurring within a specified date and time range.
   *
   * @param from the start date and time of the range (inclusive)
   * @param to   the end date and time of the range (inclusive)
   * @return a list of events within the given time range
   */
  List<Event> getEventsInRange(LocalDateTime from, LocalDateTime to);

  /**
   * Checks whether the calendar is busy at the specified time.
   *
   * @param time the date and time to check
   * @return {@code true} if there is an event during the specified time, {@code false} otherwise
   */
  boolean isBusy(LocalDateTime time);

  /**
   * //TODO
   */
  List<String> getCalendarNames() ;
}
