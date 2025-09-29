package commands;

import java.time.LocalDate;

import model.CalendarModel;

/**
 * Command to copy all events occurring on a specific date to another date in a target calendar.
 */
public class CopyEventsOnDateImpl implements Command {
  private final String toCalendar;
  private final LocalDate sourceDate;
  private final LocalDate targetDate;

  /**
   * Constructs the command to copy events on a given date.
   *
   * @param toCalendar the target calendar name
   * @param sourceDate the date of events to copy from
   * @param targetDate the date to copy events to in the target calendar
   */
  public CopyEventsOnDateImpl(String toCalendar, LocalDate sourceDate, LocalDate targetDate) {
    this.toCalendar = toCalendar;
    this.sourceDate = sourceDate;
    this.targetDate = targetDate;
  }

  @Override
  public void execute(CalendarModel model) {
    model.copyEventsOnDate(toCalendar, sourceDate, targetDate);
  }
}
