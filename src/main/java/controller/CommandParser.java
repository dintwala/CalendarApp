package controller;

import commands.Command;
import commands.CopyEventImpl;
import commands.CopyEventInRangeImpl;
import commands.CopyEventsOnDateImpl;
import commands.CreateCalendarImpl;
import commands.CreateEventImpl;
import commands.CreateEventSeriesImpl;
import commands.EditCalendarNameImpl;
import commands.EditCalendarTimeZoneImpl;
import commands.EditEventImpl;
import commands.ExitImpl;
import commands.QueryEventsImpl;
import commands.ShowStatusImpl;

import java.time.LocalDateTime;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Arrays;

import commands.UseCalendarImpl;
import model.CalendarModel;
import model.Event;

/**
 * Parses user input strings and converts them into appropriate {@code Command} objects
 * for execution by the calendar system.
 */
public class CommandParser {

  /**
   * Parses a raw string input and returns the corresponding Command.
   *
   * @param input the raw user input string
   * @return a Command that represents the user's request
   * @throws IllegalArgumentException if the input cannot be parsed
   */
  public static Command parse(String input) {
    input = input.strip();
    if (input.equalsIgnoreCase("exit")) {
      return new ExitImpl();
    }

    try {
      String[] tokens = input.split(" ");
      if (tokens.length < 3) throw new IllegalArgumentException("Command too short");

      switch (tokens[0].toLowerCase()) {
        case "create":
          if (tokens[1].equals("calendar")) {
            return parseCreateCalendarCommand(tokens);
          }
          return parseCreateCommand(input);
        case "edit":
          if (tokens[1].equals("calendar")) {
            return parseEditCalendarCommand(tokens);
          }
          return parseEditCommand(input);
        case "use":
          return parseUseCalendarCommand(tokens);
        case "copy":
          return parseCopyCommand(tokens);
        case "print":
          return parsePrintCommand(input);
        case "show":
          return parseShowCommand(input);
        default:
          throw new IllegalArgumentException();
      }
    } catch (IllegalArgumentException e) {
      throw new IllegalArgumentException("Unknown command: " + input);
    }

  }

  /**
   * Parses a "use calendar" command and returns the corresponding {@code UseCalendarImpl} command.
   *
   * @param tokens the tokenized user input
   * @return a Command to set the active calendar
   * @throws IllegalArgumentException if the command format is invalid
   */
  private static Command parseUseCalendarCommand(String[] tokens) {
    if (tokens.length < 4 || !tokens[1].equals("calendar") || !tokens[2].equals("--name")) {
      throw new IllegalArgumentException("Invalid use calendar command");
    }
    return new UseCalendarImpl(tokens[3]);
  }

  private static Command parseCopyCommand(String[] tokens) {
    if (tokens[1].equals("event")) {
      if (tokens.length < 10
              || !tokens[3].equals("--from")
              || !tokens[5].equals("--to")
              || !tokens[7].equals("--at")
              || !tokens[9].equals("--newtime")) {
        throw new IllegalArgumentException("Invalid copy event command format.");
      }

      String subject = tokens[2];
      String toCal = tokens[6];
      LocalDateTime originalStart = LocalDateTime.parse(tokens[8]);
      LocalDateTime newStart = LocalDateTime.parse(tokens[10]);

      return new CopyEventImpl(toCal, subject, originalStart, newStart);
    }

    if (tokens[1].equals("events") && tokens[2].equals("on")) {
      LocalDate sourceDate = LocalDate.parse(tokens[3]);
      String targetCalendar = tokens[5];
      LocalDate targetDate = LocalDate.parse(tokens[7]);
      return new CopyEventsOnDateImpl(targetCalendar, sourceDate, targetDate);
    }

    if (tokens[1].equals("events") && tokens[2].equals("between")) {
      LocalDate start = LocalDate.parse(tokens[3]);
      LocalDate end = LocalDate.parse(tokens[5]);
      String targetCalendar = tokens[7];
      LocalDate newStart = LocalDate.parse(tokens[9]);
      return new CopyEventInRangeImpl(targetCalendar, start, end, newStart);
    }

    throw new IllegalArgumentException("Invalid copy command");
  }


  /**
   * Handles the parsing logic for "create" commands.
   * Supports both single event creation and event series creation with repeat rules.
   *
   * @param input the raw user input string
   * @return a Command to create an event or event series
   */
  private static Command parseCreateCommand(String input) {
    String subject;
    if (input.contains("\"")) {
      int start = input.indexOf('"');
      int end = input.indexOf('"', start + 1);
      subject = input.substring(start + 1, end);
      input = input.substring(0, start) + subject.replaceAll(" ", "_")
              + input.substring(end + 1);
    }

    String[] tokens = input.split(" ");
    int subjectIndex = 2;
    String sub = tokens[subjectIndex].replaceAll("_", " ");

    String location = "N/A";
    String description = "";
    String status = "scheduled";

    // FIRST handle "from ... to ..." — must come before "on ..."
    if (input.contains("from") && input.contains("to")) {
      LocalDateTime start = LocalDateTime.parse(tokens[subjectIndex + 2]);
      LocalDateTime end = LocalDateTime.parse(tokens[subjectIndex + 4]);

      // Handle optional properties: location=..., description=..., status=...
      for (int i = subjectIndex + 5; i < tokens.length; i++) {
        if (tokens[i].startsWith("location=")) {
          location = tokens[i].substring("location=".length());
        } else if (tokens[i].startsWith("description=")) {
          description = tokens[i].substring("description=".length());
        } else if (tokens[i].startsWith("status=")) {
          status = tokens[i].substring("status=".length());
        }
      }

      return new CreateEventImpl(sub, start, end, location, description, status);
    }

    // THEN handle "on ..."
    if (input.contains("on")) {
      LocalDate date = LocalDate.parse(tokens[subjectIndex + 2]);
      LocalDateTime start = date.atTime(8, 0);
      LocalDateTime end = date.atTime(17, 0);
      return new CreateEventImpl(sub, start, end, location, description, status);
    }

    throw new IllegalArgumentException("Unrecognized create event command: " + input);
  }

  /**
   * Parses the "create calendar" command and returns a {@code CreateCalendarImpl} command.
   *
   * @param tokens the tokenized user input
   * @return a Command to create a new calendar
   * @throws IllegalArgumentException if calendar name or timezone are missing or invalid
   */
  private static Command parseCreateCalendarCommand(String[] tokens) {
    String name = null;
    String timezone = null;

    for (int i = 0; i < tokens.length; i++) {
      if (tokens[i].equals("--name")) {
        name = tokens[i + 1];
      } else if (tokens[i].equals("--timezone")) {
        timezone = tokens[i + 1];
      }
    }

    if (name == null || timezone == null) {
      throw new IllegalArgumentException("Missing calendar name or timezone");
    }
    try {
      return new CreateCalendarImpl(name, new ArrayList<>(), ZoneId.of(timezone));
    } catch (Exception e) {
      throw new IllegalArgumentException("Invalid time zone!");
    }
  }

  private static Command parseEditCalendarCommand(String[] tokens) {
    String name = null;
    String property = null;
    String value = null;

    for (int i = 0; i < tokens.length; i++) {
      if (tokens[i].equals("--name")) {
        name = tokens[i + 1];
      } else if (tokens[i].equals("--property")) {
        property = tokens[i + 1];
        value = tokens[i + 2];
      }
    }

    if (name == null || property == null || value == null) {
      throw new IllegalArgumentException("Invalid edit calendar command");
    }

    if (property.equals("timezone")) {
      return new EditCalendarTimeZoneImpl(name, value);
    } else if (property.equals("name")) {
      return new EditCalendarNameImpl(name, value);
    } else {
      throw new IllegalArgumentException("Unrecognized calendar property: " + property);
    }
  }

  /**
   * Parses an "edit" command and returns a Command that modifies an event.
   *
   * @param input the raw user input string
   * @return a Command to edit an event
   */
  private static Command parseEditCommand(String input) {
    String[] tokens = input.split(" ");
    String scope = tokens[1];
    String property = tokens[2];
    int subjectIndex = 3;

    String subject;
    if (tokens[subjectIndex].startsWith("\"")) {
      StringBuilder sb = new StringBuilder();
      while (!tokens[subjectIndex].endsWith("\"")) {
        sb.append(tokens[subjectIndex++].replace("\"", "")).append(" ");
      }
      sb.append(tokens[subjectIndex].replace("\"", ""));
      subject = sb.toString();
    } else {
      subject = tokens[subjectIndex];
    }

    LocalDateTime start = LocalDateTime.parse(tokens[subjectIndex + 2]);
    String newValue = String.join(" ", Arrays.copyOfRange(
                    tokens, subjectIndex + 4, tokens.length
            )
    );

    return new EditEventImpl(scope, property, subject, start, newValue);
  }

  /**
   * Parses a "print" command, either for a single date or a date range.
   *
   * @param input the raw user input string
   * @return a Command to query and print events
   */
  private static Command parsePrintCommand(String input) {
    String[] tokens = input.split(" ");
    if (tokens[1].equals("events") && tokens[2].equals("on")) {
      LocalDate date = LocalDate.parse(tokens[3]);
      return new QueryEventsImpl(date);
    }
    if (tokens[1].equals("events") && tokens[2].equals("from")) {
      LocalDateTime start = LocalDateTime.parse(tokens[3]);
      LocalDateTime end = LocalDateTime.parse(tokens[5]);
      return new QueryEventsImpl(start, end);
    }
    throw new IllegalArgumentException("Unsupported print command");
  }

  /**
   * Parses a "show status" command to check availability at a specific time.
   *
   * @param input the raw user input string
   * @return a Command that shows the user's busy/free status
   */
  private static Command parseShowCommand(String input) {
    String[] tokens = input.split(" ");
    if (tokens[1].equals("status") && tokens[2].equals("on")) {
      LocalDateTime dateTime = LocalDateTime.parse(tokens[3]);
      return new ShowStatusImpl(dateTime);
    }
    throw new IllegalArgumentException("Unsupported show command");
  }
}

