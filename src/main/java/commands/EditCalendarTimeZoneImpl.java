package commands;

import model.CalendarModel;

/**
 * Command to update the timezone of an existing calendar.
 */
public class EditCalendarTimeZoneImpl implements Command {
  private String calendarName;
  private String newTimeZone;

  /**
   * Constructs the command to update calendar timezone.
   *
   * @param calendarName the name of the calendar to update
   * @param newTimeZone  the new timezone string (e.g., "Europe/Paris")
   */
  public EditCalendarTimeZoneImpl(String calendarName, String newTimeZone) {
    this.calendarName = calendarName;
    this.newTimeZone = newTimeZone;
  }

  @Override
  public void execute(CalendarModel model) {
    model.editTimeZone(newTimeZone, calendarName);
  }
}
