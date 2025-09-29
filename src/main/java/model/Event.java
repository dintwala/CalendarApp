package model;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Represents a calendar event with subject, time span, location, description, and status.
 */
public class Event {
  private final String subject;
  private final LocalDateTime start;
  private final LocalDateTime end;
  private final String location;
  private final String description;
  private final String status;

  private Event(Builder builder) {
    this.subject = builder.subject;
    this.start = builder.start;
    this.end = builder.end;
    this.location = builder.location;
    this.description = builder.description;
    this.status = builder.status;
  }

  public static class Builder {
    private final String subject;
    private final LocalDateTime start;
    private final LocalDateTime end;
    private String location = "N/A";
    private String description = "";
    private String status = "scheduled";

    public Builder(String subject, LocalDateTime start, LocalDateTime end) {
      this.subject = subject;
      this.start = start;
      this.end = end;
    }

    public Builder location(String location) {
      this.location = location;
      return this;
    }

    public Builder description(String description) {
      this.description = description;
      return this;
    }

    public Builder status(String status) {
      this.status = status;
      return this;
    }

    public Event build() {
      return new Event(this);
    }
  }

  public String getSubject() {
    return subject;
  }

  public LocalDateTime getStart() {
    return start;
  }

  public LocalDateTime getEnd() {
    return end;
  }

  public String getLocation() {
    return location;
  }

  public String getDescription() {
    return description;
  }

  public String getStatus() {
    return status;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (!(o instanceof Event)) return false;
    Event event = (Event) o;
    return subject.equals(event.subject) && start.equals(event.start) && end.equals(event.end);
  }

  @Override
  public int hashCode() {
    return Objects.hash(subject, start, end);
  }

  @Override
  public String toString() {
    return String.format("%s: %s to %s at %s [%s]", subject, start, end,
            location == null ? "No Location" : location, status);
  }
}
