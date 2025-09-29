package commands;

import model.CalendarModel;
import model.Event;

import java.util.List;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * A command that queries events either for a specific date or within a date-time range.
 */
public class QueryEventsImpl implements Command {
  private final LocalDate date;
  private final LocalDateTime start;
  private final LocalDateTime end;
  private final boolean isRange;

  /**
   * Constructs a query for all events on a specific date.
   *
   * @param date the date to search for events
   */
  public QueryEventsImpl(LocalDate date) {
    this.date = date;
    this.start = null;
    this.end = null;
    this.isRange = false;
  }

  /**
   * Constructs a query for all events in a date-time range.
   *
   * @param start the start of the time range
   * @param end   the end of the time range
   */
  public QueryEventsImpl(LocalDateTime start, LocalDateTime end) {
    this.date = null;
    this.start = start;
    this.end = end;
    this.isRange = true;
  }

  @Override
  public void execute(CalendarModel model) {
    List<Event> events;
    if (isRange) {
      events = model.getEventsInRange(start, end);
    } else {
      events = model.getEventsOn(date);
    }

    for (Event e : events) {
      System.out.println(e);
    }
  }
}
