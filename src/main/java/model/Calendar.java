package model;

import java.util.ArrayList;
import java.time.ZoneId;

/**
 * Represents a calendar that contains a collection of events and has an associated time zone.
 */
public class Calendar {
  private String name;
  public ArrayList<Event> events;
  private ZoneId timeZone;

  /**
   * Constructs a Calendar instance using the given Builder.
   *
   * @param builder the Builder instance containing calendar properties
   */
  public Calendar(Builder builder) {
    this.name = builder.name;
    this.events = builder.events;
    this.timeZone = builder.timeZone;
  }

  /**
   * Builder class to facilitate construction of {@code Calendar} objects.
   */
  public static class Builder {
    private String name;
    private ArrayList<Event> events;
    private ZoneId timeZone;

    /**
     * Constructs a Builder with required parameters for calendar creation.
     * If the provided timeZone is null, defaults to "America/New_York".
     *
     * @param name     the name of the calendar
     * @param events   the list of events for the calendar
     * @param timeZone the time zone of the calendar, or null to use default
     */
    public Builder(String name, ArrayList<Event> events, ZoneId timeZone) {
      this.name = name;
      this.events = events;
      if (timeZone == null) {
        this.timeZone = ZoneId.of("America/New_York");
      } else {
        this.timeZone = timeZone;
      }
    }

    /**
     * Builds and returns a new Calendar instance using the current builder settings.
     *
     * @return a new Calendar instance
     */
    public Calendar build() {
      return new Calendar(this);
    }
  }

  /**
   * Returns the name of the calendar.
   *
   * @return the calendar's name
   */
  public String getName() {
    return this.name;
  }

  /**
   * Returns a new list containing all events in this calendar.
   * Modifications to the returned list do not affect the calendar's internal event list.
   *
   * @return a copy of the calendar's events list
   */
  public ArrayList<Event> getEvents() {
    return new ArrayList<>(this.events);
  }

  /**
   * Sets the time zone for this calendar.
   *
   * @param z the new time zone to be set
   */
  public void setTimeZone(ZoneId z) {
    this.timeZone = z;
  }

  /**
   * Returns the time zone of this calendar.
   *
   * @return the calendar's time zone
   */
  public ZoneId getTimeZone() {
    return this.timeZone;
  }

  /**
   * Sets a new name for this calendar.
   *
   * @param newName the new name to assign to the calendar
   */
  public void setName(String newName) {
    this.name = newName;
  }
}
