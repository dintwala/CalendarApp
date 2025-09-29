package commands;

import java.time.ZoneId;
import java.util.ArrayList;
import java.util.TimeZone;

import model.Calendar;
import model.CalendarModel;
import model.Event;

/**
 * Command to create a calendar with a name, events, and an optional timezone.
 */
public class CreateCalendarImpl implements Command {
  private String name;
  private ArrayList<Event> events;
  private ZoneId timeZone;

  /**
   * Constructs a CreateCalendarImpl command with name and events.
   *
   * @param name   the calendar name
   * @param events the initial list of events for the calendar
   */
  public CreateCalendarImpl(String name, ArrayList<Event> events) {
    this.name = name;
    this.events = events;
    this.timeZone = TimeZone.getDefault().toZoneId();
  }

  /**
   * Constructs a CreateCalendarImpl command with name, events, and timezone.
   *
   * @param name     the calendar name
   * @param events   the initial list of events for the calendar
   * @param timeZone the timezone of the calendar
   */
  public CreateCalendarImpl(String name, ArrayList<Event> events, ZoneId timeZone) {
    this.name = name;
    this.events = events;
    this.timeZone = timeZone;
  }

  @Override
  public void execute(CalendarModel model) {
    Calendar calendar = new Calendar.Builder(name, events, timeZone).build();
    model.createCalendar(calendar);
  }
}
