package commands;

import java.time.LocalDateTime;

import model.CalendarModel;

/**
 * A command that shows the user's availability status at a specific time.
 */
public class ShowStatusImpl implements Command {
  private final LocalDateTime time;

  /**
   * Constructs a ShowStatusImpl for the given date and time.
   *
   * @param time the time to check for availability
   */
  public ShowStatusImpl(LocalDateTime time) {
    this.time = time;
  }

  @Override
  public void execute(CalendarModel model) {
    if (model.isBusy(time)) {
      System.out.println("You are busy at this time.");
    } else {
      System.out.println("You are free at this time.");
    }
  }
}
