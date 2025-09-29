package view;

import controller.GUIController;
import model.Calendar;
import model.Event;

import javax.swing.*;

import java.awt.*;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;

/**
 * The main graphical user interface for the calendar application.
 * Provides functionality to navigate months, switch between calendars,
 * create new calendars, and view/edit events on specific days.
 */
public class CalendarGUIView extends JFrame {

  private final GUIController controller;
  private JComboBox<String> calendarDropdown;
  private JPanel monthPanel;
  private NavigationPanel navPanel;

  private YearMonth currentMonth;
  private Calendar currentCalendar;
  private boolean isRefreshing = false;

  /**
   * Constructs the CalendarGUIView with the specified controller.
   *
   * @param controller the GUIController instance managing data and actions
   */
  public CalendarGUIView(GUIController controller) {
    this.controller = controller;
    this.currentMonth = YearMonth.now();
    this.currentCalendar = null;

    setTitle("Calendar Application");
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setSize(1000, 700);
    setLocationRelativeTo(null);

    setupLayout();
  }

  /**
   * Makes the GUI visible.
   */
  public void display() {
    setVisible(true);
  }

  /**
   * Sets up the main layout including navigation controls,
   * calendar selection, and month display.
   */
  private void setupLayout() {
    setLayout(new BorderLayout());

    JPanel topPanel = new JPanel(new BorderLayout());

    navPanel = new NavigationPanel();
    navPanel.setOnPrev(() -> {
      currentMonth = currentMonth.minusMonths(1);
      refreshMonth();
    });
    navPanel.setOnNext(() -> {
      currentMonth = currentMonth.plusMonths(1);
      refreshMonth();
    });

    JButton newCalendarButton = new JButton("New Calendar");
    newCalendarButton.addActionListener(e -> {
      String name = JOptionPane.showInputDialog(this, "Enter calendar name:");
      String timeZone = JOptionPane.showInputDialog(this, "Enter time zone (in format like 'America/New_York'):");
      if (name != null && !name.trim().isEmpty()) {
        controller.createCalendar(name.trim(), timeZone);
        refreshCalendarList();
        calendarDropdown.setSelectedItem(name.trim());
      }
    });

    calendarDropdown = new JComboBox<>();
    refreshCalendarList();
    calendarDropdown.addActionListener(e -> {
      if (isRefreshing) return;
      String selected = (String) calendarDropdown.getSelectedItem();
      if (selected != null) {
        currentCalendar = controller.getCalendar(selected);
        controller.setActiveCalendar(selected);
        refreshMonth();
      }
    });

    JPanel rightPanel = new JPanel(new FlowLayout());
    rightPanel.add(calendarDropdown);
    rightPanel.add(newCalendarButton);

    topPanel.add(navPanel, BorderLayout.CENTER);
    topPanel.add(rightPanel, BorderLayout.EAST);
    add(topPanel, BorderLayout.NORTH);


    monthPanel = new JPanel();
    add(monthPanel, BorderLayout.CENTER);

    refreshMonth();
  }

  /**
   * Refreshes the list of calendars in the dropdown menu.
   * If no calendar is selected or the current one is not available,
   * selects the first calendar in the list.
   */
  private void refreshCalendarList() {
    isRefreshing = true;

    List<String> calendars = controller.getCalendarNames();
    calendarDropdown.removeAllItems();
    for (String cal : calendars) {
      calendarDropdown.addItem(cal);
    }

    if (calendars.isEmpty()) {
      currentCalendar = null;
    } else {
      if (currentCalendar == null || !calendars.contains(currentCalendar.getName())) {
        String firstCal = calendars.get(0);
        currentCalendar = controller.getCalendar(firstCal);
        calendarDropdown.setSelectedItem(firstCal);
      } else {
        calendarDropdown.setSelectedItem(currentCalendar.getName());
      }
    }

    isRefreshing = false;
  }

  /**
   * Refreshes the month view with days and events.
   * Updates the navigation panel label and displays events on each day.
   */
  private void refreshMonth() {
    monthPanel.removeAll();
    monthPanel.setLayout(new GridLayout(0, 7));

    navPanel.setMonthText(currentMonth.getMonth() + " " + currentMonth.getYear());
    navPanel.setTimeZoneText(controller.getTimeZone(currentCalendar.getName()));

    String[] days = {"Sun", "Mon", "Tue", "Wed", "Thu", "Fri", "Sat"};
    for (String day : days) {
      JLabel lbl = new JLabel(day, JLabel.CENTER);
      lbl.setFont(lbl.getFont().deriveFont(Font.BOLD));
      monthPanel.add(lbl);
    }

    LocalDate firstDay = currentMonth.atDay(1);
    int valueOfDayOfWeek = firstDay.getDayOfWeek().getValue(); // Monday=1 ... Sunday=7
    int leadingBlanks = valueOfDayOfWeek % 7;

    for (int i = 0; i < leadingBlanks; i++) {
      monthPanel.add(new JLabel(""));
    }

    int daysInMonth = currentMonth.lengthOfMonth();
    for (int day = 1; day <= daysInMonth; day++) {
      LocalDate date = currentMonth.atDay(day);
      List<Event> events = controller.getEventsOn(date);

      StringBuilder label = new StringBuilder("<html><b>" + day + "</b>");
      for (Event e : events) {
        label.append("<br>").append(e.getSubject());
      }
      label.append("</html>");

      JButton dayButton = new JButton(label.toString());
      if (!events.isEmpty()) {
        dayButton.setBackground(Color.CYAN);
      }
      dayButton.setToolTipText("Click to view/edit events");
      dayButton.addActionListener(e -> showEventDialog(date));
      monthPanel.add(dayButton);
    }

    monthPanel.revalidate();
    monthPanel.repaint();
  }

  /**
   * Opens a dialog to view or edit events on the specified date.
   *
   * @param date the LocalDate to view/edit events
   */
  private void showEventDialog(LocalDate date) {
    EventDialog dialog = new EventDialog(this, controller, date);
    dialog.setVisible(true);
    refreshMonth();
  }
}
