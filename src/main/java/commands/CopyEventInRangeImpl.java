package commands;

import java.time.LocalDate;

import model.CalendarModel;

/**
 * Command to copy all events within a date range to a target calendar starting at a new date.
 */
public class CopyEventInRangeImpl implements Command {
  private String toCalendar;
  private LocalDate from;
  private LocalDate to;
  private LocalDate newStart;

  /**
   * Constructs the command to copy events in a date range.
   *
   * @param toCalendar the target calendar name
   * @param from       the start date of the source range (inclusive)
   * @param to         the end date of the source range (inclusive)
   * @param newStart   the new start date in the target calendar to copy events to
   * @throws IllegalArgumentException if {@code to} is before {@code from}
   */
  public CopyEventInRangeImpl(String toCalendar, LocalDate from, LocalDate to, LocalDate newStart) {
    this.toCalendar = toCalendar;
    this.from = from;
    this.to = to;
    this.newStart = newStart;

    if (to.isBefore(from)) {
      throw new IllegalArgumentException("End of interval must be after start.");
    }
  }

  @Override
  public void execute(CalendarModel model) {
    model.copyEventsInRange(toCalendar, from, to, newStart);
  }
}
