package commands;

import java.time.LocalDateTime;

import model.CalendarModel;

/**
 * Command to copy a single event from one date to another in a specified calendar.
 */
public class CopyEventImpl implements Command {
  private String toCal;
  private String subject;
  private LocalDateTime originalStart;
  private LocalDateTime newStart;

  /**
   * Constructs a command to copy an event.
   *
   * @param toCal         the name of the target calendar
   * @param subject       the subject of the event to copy
   * @param originalStart the original start datetime of the event
   * @param newStart      the new start datetime for the copied event
   */
  public CopyEventImpl(String toCal, String subject, LocalDateTime originalStart, LocalDateTime newStart) {
    this.toCal = toCal;
    this.subject = subject;
    this.originalStart = originalStart;
    this.newStart = newStart;
  }

  @Override
  public void execute(CalendarModel model) {
    model.copyEvent(toCal, subject, originalStart, newStart);
  }
}
