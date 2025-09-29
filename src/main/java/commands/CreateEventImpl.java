package commands;

import model.CalendarModel;
import model.Event;

/**
 * A command that creates a single event and adds it to the calendar.
 */
public class CreateEventImpl implements Command {
  private final String subject;
  private final java.time.LocalDateTime start;
  private final java.time.LocalDateTime end;
  private final String location;
  private final String description;
  private final String status;

  public CreateEventImpl(String subject, java.time.LocalDateTime start,
                         java.time.LocalDateTime end,
                         String location, String description, String status) {
    this.subject = subject;
    this.start = start;
    this.end = end;
    this.location = location;
    this.description = description;
    this.status = status;
  }

  @Override
  public void execute(CalendarModel model) {
    Event event = new Event.Builder(subject, start, end)
            .location(location)
            .description(description)
            .status(status)
            .build();
    model.createEvent(event);
  }
}
