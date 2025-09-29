package main;

import commands.Command;
import controller.CommandParser;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

import controller.GUIController;
import model.CalendarModel;
import model.CalendarModelImpl;
import view.CalendarGUIView;

/**
 * Entry point for the Calendar Application.
 * Supports two modes of operation: interactive mode (console input) and
 * headless mode (input from file).
 */
public class CalendarApp {

  /**
   * Main method to start the Calendar application.
   *
   * @param args command-line arguments.
   */
  public static void main(String[] args) {
    CalendarModel model = new CalendarModelImpl();
    if (args.length == 0) {
      // No arguments = GUI mode
      runGUI(model);
      return;
    }
    if (args.length < 2 || !args[0].equalsIgnoreCase("--mode")) {
      System.err.println("Usage: java CalendarApp --mode [interactive|headless <file>]");
      return;
    }

    String mode = args[1].toLowerCase();

    switch (mode) {
      case "interactive":
        runInteractive(model);
        break;
      case "headless":
        if (args.length < 3) {
          System.err.println("Missing file argument for headless mode.");
          return;
        }
        runHeadless(model, args[2]);
        break;
      default:
        System.err.println("Unknown mode: " + mode);
    }
  }

  /**
   * Runs the application in interactive mode, reading commands from the console.
   *
   * @param model the calendar model to execute commands on
   */
  private static void runInteractive(CalendarModel model) {
    Scanner scanner = new Scanner(System.in);
    CommandParser parser = new CommandParser();

    System.out.println("Welcome to the Calendar App (Interactive Mode). Type 'exit' to quit.");

    while (true) {
      System.out.print("> ");
      String input = scanner.nextLine().trim();

      try {
        Command command = parser.parse(input);
        command.execute(model);
      } catch (IllegalArgumentException e) {
        System.err.println("Error: " + e.getMessage());
      }
    }
  }

  /**
   * Runs the application in headless mode, reading commands from a file.
   *
   * @param model    the calendar model to execute commands on
   * @param filePath path to the input file containing commands
   */
  private static void runHeadless(CalendarModel model, String filePath) {
    File file = new File(filePath);
    CommandParser parser = new CommandParser();
    boolean exitCalled = false;

    try (Scanner scanner = new Scanner(file)) {
      while (scanner.hasNextLine()) {
        String input = scanner.nextLine().trim();
        if (input.isEmpty()) continue;

        try {
          Command command = parser.parse(input);
          command.execute(model);
          if (command instanceof commands.ExitImpl) {
            exitCalled = true;
            break;
          }
        } catch (IllegalArgumentException e) {
          System.err.println("Error processing command: " + input);
          System.err.println("Reason: " + e.getMessage());
        }
      }

      if (!exitCalled) {
        System.err.println("Error: No 'exit' command found in headless mode input.");
      }

    } catch (FileNotFoundException e) {
      System.err.println("Error: File not found - " + filePath);
    }
  }
  private static void runGUI(CalendarModel model) {
    GUIController controller = new GUIController(model);
    // Create a default calendar if needed
    controller.createCalendar("Default", java.time.ZoneId.systemDefault().toString());
    controller.setActiveCalendar("Default");
    CalendarGUIView view = new CalendarGUIView(controller);
    javax.swing.SwingUtilities.invokeLater(view::display);
  }

}
