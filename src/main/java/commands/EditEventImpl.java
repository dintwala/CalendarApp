package commands;

import model.CalendarModel;

import java.time.LocalDateTime;

/**
 * A command that edits the properties of an event or event series.
 */
public class EditEventImpl implements Command {
  private final String scope;
  private final String property;
  private final String subject;
  private final LocalDateTime start;
  private final String newValue;

  /**
   * Constructs an EditEventImpl to change a property of an event.
   *
   * @param scope    the target scope: "event", "events", or "series"
   * @param property the property to edit (e.g., "location", "start")
   * @param subject  the subject of the event to edit
   * @param start    the original start time of the event
   * @param newValue the new value for the specified property
   */
  public EditEventImpl(String scope, String property, String subject, LocalDateTime start, String newValue) {
    this.scope = scope;
    this.property = property;
    this.subject = subject;
    this.start = start;
    this.newValue = newValue;
  }

  @Override
  public void execute(CalendarModel model) {
    model.editEvent(scope, property, subject, start, newValue);
  }
}
