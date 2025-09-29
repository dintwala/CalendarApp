package commands;

import model.CalendarModel;

/**
 * Command to set a specific calendar as the active calendar.
 */
public class UseCalendarImpl implements Command {
  private final String calendarName;

  /**
   * Constructs the command to set the active calendar.
   *
   * @param calendarName the name of the calendar to set active
   */
  public UseCalendarImpl(String calendarName) {
    this.calendarName = calendarName;
  }

  @Override
  public void execute(CalendarModel model) {
    model.setActiveCalendar(calendarName);
  }
}
