package controller;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;

import commands.CreateCalendarImpl;
import commands.CreateEventImpl;
import commands.CreateEventSeriesImpl;
import model.Calendar;
import model.CalendarModel;
import model.Event;

/**
 * Controller class that acts as an interface between the GUI and the calendar model.
 * Handles calendar and event operations by forwarding requests to the underlying model.
 */
public class GUIController {
  private final CalendarModel model;

  /**
   * Constructs the controller with the specified calendar model.
   *
   * @param model the calendar model instance this controller interacts with
   */
  public GUIController(CalendarModel model) {
    this.model = model;
  }

  /**
   * Creates a new calendar with the given name and timezone.
   *
   * @param name     the name of the new calendar
   * @param timezone the timezone ID string, e.g., "America/New_York"
   * @throws IllegalArgumentException if the timezone ID is invalid
   */
  public void createCalendar(String name, String timezone) {
    try {
      CreateCalendarImpl calendar = new CreateCalendarImpl(name, new ArrayList<>(), ZoneId.of(timezone));
      calendar.execute(model);
    } catch (Exception e) {
      throw new IllegalArgumentException("Time zone not found!");
    }
  }

  /**
   * Changes the name of an existing calendar.
   *
   * @param calendarName the current name of the calendar to edit
   * @param newName      the new name to assign to the calendar
   */
  public void editCalendarName(String calendarName, String newName) {
    model.editCalendarName(calendarName, newName);
  }

  /**
   * Retrieves a calendar by its name.
   *
   * @param name the name of the calendar to retrieve
   * @return the calendar object, or null if not found
   */
  public Calendar getCalendar(String name) {
    return model.getCalendar(name);
  }

  /**
   * Sets the current active calendar by name.
   *
   * @param name the name of the calendar to set as current
   */
  public void setCurrentCalendar(String name) {
    model.setCurrentCalendar(name);
  }

  /**
   * Returns the currently active calendar.
   *
   * @return the current calendar instance
   */
  public Calendar getCurrentCalendar() {
    return model.getCalendar();
  }

  /**
   * Retrieves the timezone ID string associated with a calendar.
   *
   * @param calendarName the name of the calendar
   * @return the timezone ID string, e.g., "America/New_York"
   */
  public String getTimeZone(String calendarName) {
    return model.getTimeZone(calendarName);
  }

  /**
   * Updates the timezone of a given calendar.
   *
   * @param timezone     the new timezone ID string
   * @param calendarName the name of the calendar to update
   */
  public void editTimeZone(String timezone, String calendarName) {
    model.editTimeZone(timezone, calendarName);
  }

  /**
   * Sets which calendar is currently active by its name.
   *
   * @param calendarName the name of the calendar to activate
   */
  public void setActiveCalendar(String calendarName) {
    model.setActiveCalendar(calendarName);
  }

  /**
   * Retrieves a list of all calendar names in the model.
   *
   * @return a list of calendar names as strings
   */
  public List<String> getCalendarNames() {
    return model.getCalendarNames();
  }

  /**
   * Creates a new event by executing the given event creation command.
   *
   * @param event the event creation command to execute
   */
  public void createEvent(CreateEventImpl event) {
    event.execute(model);
  }

  /**
   * Creates a new series of recurring events by executing the given series creation command.
   *
   * @param series the recurring event series creation command
   */
  public void createEventSeries(CreateEventSeriesImpl series) {
    series.execute(model);
  }

  /**
   * Edits an existing event's property.
   *
   * @param scope    the scope of the event edit (e.g., single or series)
   * @param property the property to edit (e.g., title, time)
   * @param subject  the identifier of the event to edit
   * @param start    the starting date-time of the event
   * @param newValue the new value to assign to the property
   */
  public void editEvent(String scope, String property, String subject,
                        LocalDateTime start, String newValue) {
    model.editEvent(scope, property, subject, start, newValue);
  }

  /**
   * Retrieves all events occurring on a specific date.
   *
   * @param date the date to check for events
   * @return a list of events occurring on the specified date
   */
  public List<Event> getEventsOn(LocalDate date) {
    return model.getEventsOn(date);
  }

  /**
   * Retrieves all events occurring within a specified date-time range.
   *
   * @param from the start of the date-time range (inclusive)
   * @param to   the end of the date-time range (inclusive)
   * @return a list of events occurring in the given range
   */
  public List<Event> getEventsInRange(LocalDateTime from, LocalDateTime to) {
    return model.getEventsInRange(from, to);
  }

  /**
   * Checks if the specified date-time slot is busy with an event.
   *
   * @param time the date-time to check
   * @return true if the time slot is busy; false otherwise
   */
  public boolean isBusy(LocalDateTime time) {
    return model.isBusy(time);
  }
}
