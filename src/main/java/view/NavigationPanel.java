package view;

import javax.swing.*;

import java.awt.*;

/**
 * A reusable panel component for navigating between months in a calendar UI.
 * Contains "Previous" and "Next" buttons flanking a label displaying the current month.
 */
public class NavigationPanel extends JPanel {

  private final JButton prevButton;
  private final JButton nextButton;
  private final JLabel monthLabel;
  private final JLabel timeZoneLabel;

  private Runnable onPrev;
  private Runnable onNext;

  /**
   * Constructs a NavigationPanel with Previous and Next buttons and a center label.
   * Buttons trigger their respective actions when clicked.
   */
  public NavigationPanel() {
    setLayout(new BoxLayout(this, BoxLayout.Y_AXIS)); // stack vertically

    prevButton = new JButton("<");
    nextButton = new JButton(">");
    monthLabel = new JLabel("", JLabel.CENTER);
    monthLabel.setFont(monthLabel.getFont().deriveFont(Font.BOLD, 16f));

    timeZoneLabel = new JLabel("", JLabel.CENTER);
    timeZoneLabel.setFont(timeZoneLabel.getFont().deriveFont(Font.PLAIN, 12f));

    // Horizontal nav row: <   Month   >
    JPanel navRow = new JPanel(new BorderLayout());
    navRow.add(prevButton, BorderLayout.WEST);
    navRow.add(monthLabel, BorderLayout.CENTER);
    navRow.add(nextButton, BorderLayout.EAST);

    prevButton.addActionListener(e -> {
      if (onPrev != null) onPrev.run();
    });
    nextButton.addActionListener(e -> {
      if (onNext != null) onNext.run();
    });

    add(navRow);
    add(timeZoneLabel);
  }

  /**
   * Updates the text displayed in the center label, typically showing the current month and year.
   *
   * @param text the month label text, e.g., "June 2025"
   */
  public void setMonthText(String text) {
    monthLabel.setText(text);
  }

  /**
   * Sets the time zone label text (e.g., "America/New_York").
   *
   * @param tz the time zone string
   */
  public void setTimeZoneText(String tz) {
    timeZoneLabel.setText(tz);
  }

  /**
   * Sets the callback to be invoked when the "Previous" button is clicked.
   *
   * @param onPrev a Runnable representing the action to perform on previous button click
   */
  public void setOnPrev(Runnable onPrev) {
    this.onPrev = onPrev;
  }

  /**
   * Sets the callback to be invoked when the "Next" button is clicked.
   *
   * @param onNext a Runnable representing the action to perform on next button click
   */
  public void setOnNext(Runnable onNext) {
    this.onNext = onNext;
  }
}
