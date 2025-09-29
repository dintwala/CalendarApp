package commands;

import model.CalendarModel;

/**
 * A command that exits the program when executed.
 */
public class ExitImpl implements Command {
  private boolean exited = false;

  @Override
  public void execute(CalendarModel model) {
    exited = true;
    System.out.println("Goodbye!");
  }

  /**
   * Returns whether the exit command was executed.
   *
   * @return true if exited, false otherwise
   */
  public boolean hasExited() {
    return exited;
  }
}
