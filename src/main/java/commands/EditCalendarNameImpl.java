package commands;

import model.CalendarModel;

/**
 * Command to edit the name of an existing calendar.
 */
public class EditCalendarNameImpl implements Command {
  private String calendarName;
  private String newName;

  /**
   * Constructs the command to rename a calendar.
   *
   * @param calendarName the current calendar name
   * @param newName      the new calendar name
   */
  public EditCalendarNameImpl(String calendarName, String newName) {
    this.calendarName = calendarName;
    this.newName = newName;
  }

  @Override
  public void execute(CalendarModel model) {
    model.editCalendarName(calendarName, newName);
  }
}
