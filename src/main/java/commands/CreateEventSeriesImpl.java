package commands;

import model.CalendarModel;
import model.Event;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * A command that creates a recurring series of events and adds them to the calendar.
 */
public class CreateEventSeriesImpl implements Command {
  private String calendarName;
  private final String subject;
  private final LocalDateTime start;
  private final LocalDateTime end;
  private final String weekdays;
  private final Integer count;
  private final LocalDate until;

  private final String location = "N/A";
  private final String description = "";
  private final String status = "scheduled";

  /**
   * Constructs a series command by number of repeats.
   */
  public CreateEventSeriesImpl(String calendarName, String subject, LocalDateTime start, LocalDateTime end,
                               String weekdays, int count) {
    this.calendarName = calendarName;
    this.subject = subject;
    this.start = start;
    this.end = end;
    this.weekdays = weekdays.toUpperCase();
    this.count = count;
    this.until = null;
  }

  /**
   * Constructs a series command with an end date.
   */
  public CreateEventSeriesImpl(String calendarName, String subject, LocalDateTime start, LocalDateTime end,
                               String weekdays, LocalDate until) {
    this.calendarName = calendarName;
    this.subject = subject;
    this.start = start;
    this.end = end;
    this.weekdays = weekdays.toUpperCase();
    this.until = until;
    this.count = null;
  }

  @Override
  public void execute(CalendarModel model) {
    model.setCurrentCalendar(calendarName);
    List<DayOfWeek> days = parseWeekdays(this.weekdays);
    List<Event> series = new ArrayList<>();

    LocalDate currentDate = start.toLocalDate();
    LocalDateTime cursorStart, cursorEnd;
    int added = 0;

    while ((count != null && added < count) || (until != null && !currentDate.isAfter(until))) {
      DayOfWeek day = currentDate.getDayOfWeek();
      if (days.contains(day)) {
        cursorStart = LocalDateTime.of(currentDate, start.toLocalTime());
        cursorEnd = LocalDateTime.of(currentDate, end.toLocalTime());

        Event instance = new Event.Builder(subject, cursorStart, cursorEnd)
                .location(location)
                .description(description)
                .status(status)
                .build();

        series.add(instance);
        added++;
      }
      currentDate = currentDate.plusDays(1);
    }

    for (Event e : series) {
      model.createEvent(e);
    }
  }

  private List<DayOfWeek> parseWeekdays(String weekdays) {
    List<DayOfWeek> result = new ArrayList<>();
    for (char c : weekdays.toCharArray()) {
      switch (c) {
        case 'M': result.add(DayOfWeek.MONDAY); break;
        case 'T': result.add(DayOfWeek.TUESDAY); break;
        case 'W': result.add(DayOfWeek.WEDNESDAY); break;
        case 'R': result.add(DayOfWeek.THURSDAY); break;
        case 'F': result.add(DayOfWeek.FRIDAY); break;
        case 'S': result.add(DayOfWeek.SATURDAY); break;
        case 'U': result.add(DayOfWeek.SUNDAY); break;
        default:
          throw new IllegalArgumentException("Invalid weekday abbreviation: " + c);
      }
    }
    return result;
  }
}
