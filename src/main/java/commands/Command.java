package commands;

import model.CalendarModel;

/**
 * Represents a generic command that can be executed on a calendar model.
 */
public interface Command {
  /**
   * Executes a given {@code Command} functionality.
   *
   * @param model a {@code CalendarModel} object upon which the command is performed.
   */
  void execute(CalendarModel model);
}
