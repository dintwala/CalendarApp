package view;

import commands.CreateEventImpl;
import controller.GUIController;
import model.Event;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

/**
 * A modal dialog for displaying and creating events on a specific date.
 * Allows the user to view the list of events and add new ones.
 */
public class EventDialog extends JDialog {

  private final GUIController model;
  private final LocalDate date;
  private final DefaultListModel<String> eventListModel = new DefaultListModel<>();
  private final JList<String> eventList = new JList<>(eventListModel);

  /**
   * Constructs the EventDialog for the specified date.
   *
   * @param parent the parent JFrame for modality and positioning
   * @param model the GUIController managing application data and commands
   * @param date the date for which to show and create events
   */
  public EventDialog(JFrame parent, GUIController model, LocalDate date) {
    super(parent, "Events on " + date.toString(), true);
    this.model = model;
    this.date = date;

    setLayout(new BorderLayout());

    refreshEventList();

    JButton createButton = new JButton("Create Event");
    createButton.addActionListener(this::onCreateEvent);

    add(new JScrollPane(eventList), BorderLayout.CENTER);
    add(createButton, BorderLayout.SOUTH);

    setSize(400, 300);
    setLocationRelativeTo(parent);
  }

  /**
   * Handles the creation of a new event via a form dialog.
   * Parses and validates input fields, then sends a create command to the controller.
   *
   * @param e the ActionEvent triggered by the Create Event button
   */
  private void onCreateEvent(ActionEvent e) {
    JPanel panel = new JPanel(new GridLayout(0, 2));

    JTextField subjectField = new JTextField();
    JTextField startTimeField = new JTextField("HH:MM");
    JTextField endTimeField = new JTextField("HH:MM");
    JTextField locationField = new JTextField();
    JTextField descriptionField = new JTextField();
    String[] statuses = {"Busy", "Free", "Tentative"};
    JComboBox<String> statusBox = new JComboBox<>(statuses);

    panel.add(new JLabel("Subject:"));
    panel.add(subjectField);

    panel.add(new JLabel("Start Time:"));
    panel.add(startTimeField);

    panel.add(new JLabel("End Time:"));
    panel.add(endTimeField);

    panel.add(new JLabel("Location:"));
    panel.add(locationField);

    panel.add(new JLabel("Description:"));
    panel.add(descriptionField);

    panel.add(new JLabel("Status:"));
    panel.add(statusBox);

    int result = JOptionPane.showConfirmDialog(this, panel, "Create Event",
            JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

    if (result == JOptionPane.OK_OPTION) {
      try {
        String subject = subjectField.getText().trim();
        LocalTime startTime = LocalTime.parse(startTimeField.getText().trim());
        LocalTime endTime = LocalTime.parse(endTimeField.getText().trim());
        LocalDateTime start = LocalDateTime.of(date, startTime);
        LocalDateTime end = LocalDateTime.of(date, endTime);
        String location = locationField.getText().trim();
        String description = descriptionField.getText().trim();
        String status = (String) statusBox.getSelectedItem();

        if (end.isBefore(start) || end.equals(start)) {
          throw new IllegalArgumentException("End time must be after start time.");
        }

        CreateEventImpl eventCmd = new CreateEventImpl(subject, start, end, location, description, status);
        model.createEvent(eventCmd);
        refreshEventList();
      } catch (Exception ex) {
        JOptionPane.showMessageDialog(this,
                "Failed to create event: " + ex.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
      }
    }
  }

  /**
   * Refreshes the list of events displayed in the dialog for the current date.
   */
  private void refreshEventList() {
    eventListModel.clear();
    List<Event> events = model.getEventsOn(date);
    for (Event e : events) {
      eventListModel.addElement(String.format("%s [%s - %s]",
              e.getSubject(),
              e.getStart().toLocalTime(),
              e.getEnd().toLocalTime()));
    }
  }

}
