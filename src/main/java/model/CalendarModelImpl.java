package model;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.*;
import java.util.stream.Collectors;

/**
 * The default implementation of the {@link CalendarModel} interface.
 */
public class CalendarModelImpl implements CalendarModel {
  private Map<String, Calendar> calendars = new HashMap<>();
  private Calendar currentCalendar = null;

  /**
   * Adds a new calendar with a unique name.
   */
  public void createCalendar(Calendar c) {
    String name = c.getName();
    if (calendars.containsKey(name)) {
      throw new IllegalArgumentException("Calendar already exists");
    }
    calendars.put(name, c);
    if (currentCalendar == null) {
      currentCalendar = c;
    }
  }

  /**
   * Sets the active calendar by name.
   */
  public void setCurrentCalendar(String name) {
    if (!calendars.containsKey(name)) {
      throw new IllegalArgumentException("No such calendar: " + name);
    }
    currentCalendar = calendars.get(name);
  }

  public Calendar getCalendar() {
    return currentCalendar;
  }

  @Override
  public void editTimeZone(String z, String calendarName) {
    if (!calendars.containsKey(calendarName)) {
      throw new IllegalArgumentException("No such calendar: " + calendarName);
    }
    Calendar calendar = calendars.get(calendarName);
    try {
      calendar.setTimeZone(ZoneId.of(z));
    } catch (Exception e) {
      throw new IllegalArgumentException("Invalid timezone: " + z);
    }
  }

  @Override
  public void setActiveCalendar(String calendarName) {
    if (!calendars.containsKey(calendarName)) {
      throw new IllegalArgumentException("No calendar exists with name: " + calendarName);
    }
    this.currentCalendar = calendars.get(calendarName);
  }


  @Override
  public void copyEventsOnDate(String toCalendar,
                               LocalDate sourceDate, LocalDate targetDate) {
    Calendar source = currentCalendar;
    Calendar target = calendars.get(toCalendar);
    if (source == null || target == null) {
      throw new IllegalArgumentException("Invalid calendar");
    }

    List<Event> eventsToCopy = source.getEvents().stream()
            .filter(e -> e.getStart().toLocalDate().equals(sourceDate))
            .collect(Collectors.toList());

    if (eventsToCopy.isEmpty()) return;

    // Use the time difference between the source and target day
    Duration dateOffset = Duration.between(
            eventsToCopy.get(0).getStart().toLocalDate().atStartOfDay(),
            targetDate.atStartOfDay()
    );

    for (Event e : eventsToCopy) {
      Event copied = new Event.Builder(
              e.getSubject(),
              e.getStart().plus(dateOffset),
              e.getEnd().plus(dateOffset)
      ).location(e.getLocation())
              .description(e.getDescription())
              .status(e.getStatus())
              .build();

      if (!isConflict(target, copied)) {
        target.getEvents().add(copied);
      } else {
        throw new IllegalArgumentException("Conflict when copying event: " + e.getSubject());
      }
    }
  }


  @Override
  public void copyEvent(String toCalendar,
                        String subject, LocalDateTime originalStart, LocalDateTime newStart) {
    Calendar source = currentCalendar;
    Calendar target = calendars.get(toCalendar);
    if (source == null || target == null) throw new IllegalArgumentException("Invalid calendar");

    for (Event e : source.getEvents()) {
      if (e.getSubject().equals(subject) && e.getStart().equals(originalStart)) {
        Duration offset = Duration.between(e.getStart(), newStart);

        Event.Builder builder = new Event.Builder(
                e.getSubject(),
                e.getStart().plus(offset),
                e.getEnd().plus(offset)
        );
        builder.location(e.getLocation())
                .description(e.getDescription())
                .status(e.getStatus());

        Event copied = builder.build();

        if (!isConflict(target, copied)) {
          target.getEvents().add(copied);
        } else {
          throw new IllegalArgumentException("Conflict when copying event");
        }
        break;
      }
    }
  }

  @Override
  public void copyEventsInRange(String toCalendar, LocalDate from, LocalDate to, LocalDate newStart) {
    Calendar source = currentCalendar;
    Calendar target = calendars.get(toCalendar);
    if (source == null || target == null) throw new IllegalArgumentException("Invalid calendar");

    List<Event> eventsToCopy = source.getEvents().stream()
            .filter(e -> !e.getEnd().isBefore(from.atStartOfDay()) && !e.getStart().isAfter(to.atStartOfDay()))
            .sorted(Comparator.comparing(Event::getStart))
            .collect(Collectors.toList());

    if (eventsToCopy.isEmpty()) return;

    Duration offset = Duration.between(eventsToCopy.get(0).getStart(), newStart);

    for (Event e : eventsToCopy) {
      Event.Builder builder = new Event.Builder(
              e.getSubject(),
              e.getStart().plus(offset),
              e.getEnd().plus(offset)
      );
      builder.location(e.getLocation())
              .description(e.getDescription())
              .status(e.getStatus());

      Event copied = builder.build();

      if (!isConflict(target, copied)) {
        target.getEvents().add(copied);
      } else {
        throw new IllegalArgumentException("Conflict when copying event: " + e.getSubject());
      }
    }
  }

  // Utility
  private boolean isConflict(Calendar calendar, Event event) {
    return calendar.getEvents().stream()
            .anyMatch(e -> !(event.getEnd().isBefore(e.getStart()) || event.getStart().isAfter(e.getEnd())));
  }


  @Override
  public String getTimeZone(String calendarName) {
    if (!calendars.containsKey(calendarName)) {
      throw new IllegalArgumentException("No such calendar: " + calendarName);
    }
    Calendar calendar = calendars.get(calendarName);
    ZoneId tz = calendar.getTimeZone();
    return tz.toString();
  }

  public Calendar getCalendar(String name) {
    return calendars.get(name);
  }

  public void createEvent(Event e) {
    if (currentCalendar == null) {
      throw new IllegalStateException("No active calendar selected.");
    }
    currentCalendar.events.add(e);
  }

  public void createEventSeries(EventSeries series) {
    if (currentCalendar == null) {
      throw new IllegalStateException("No active calendar selected.");
    }
    currentCalendar.getEvents().addAll(series.getEvents());
  }

  @Override
  public void editCalendarName(String CalendarName, String newName) {
    Calendar c;
    try {
      c = calendars.get(CalendarName);
    } catch (Exception e) {
      throw new IllegalArgumentException("Invalid calendar: " + CalendarName);
    }
    if (calendars.containsKey(newName)) {
      throw new IllegalArgumentException("Calendar with that name already exists");
    } else if (c.getName().equals(newName)) {
      throw new IllegalArgumentException("Calendar already has that name!");
    }
    calendars.remove(c.getName(), c);
    c.setName(newName);
    calendars.put(c.getName(), c);
  }

  public void editEvent(String scope, String property, String subject,
                        LocalDateTime start, String newValue) {
    if (currentCalendar == null) {
      throw new IllegalStateException("No active calendar selected.");
    }

    List<Event> events = currentCalendar.getEvents();
    for (int i = 0; i < events.size(); i++) {
      Event event = events.get(i);
      if (event.getSubject().equals(subject) && event.getStart().equals(start)) {
        Event.Builder builder = new Event.Builder(
                property.equalsIgnoreCase("subject") ? newValue : event.getSubject(),
                property.equalsIgnoreCase("start") ? LocalDateTime.parse(newValue) : event.getStart(),
                property.equalsIgnoreCase("end") ? LocalDateTime.parse(newValue) : event.getEnd()
        );

        builder.location(property.equalsIgnoreCase("location") ? newValue : event.getLocation());
        builder.description(property.equalsIgnoreCase("description") ? newValue : event.getDescription());
        builder.status(property.equalsIgnoreCase("status") ? newValue : event.getStatus());

        Event updatedEvent = builder.build();
        events.set(i, updatedEvent);
        break;
      }
    }
  }

  public List<Event> getEventsOn(LocalDate date) {
    if (currentCalendar == null) {
      throw new IllegalStateException("No active calendar selected.");
    }

    return currentCalendar.getEvents().stream()
            .filter(e -> e.getStart().toLocalDate().equals(date))
            .collect(Collectors.toList());
  }

  public List<Event> getEventsInRange(LocalDateTime from, LocalDateTime to) {
    if (currentCalendar == null) {
      throw new IllegalStateException("No active calendar selected.");
    }

    return currentCalendar.getEvents().stream()
            .filter(e -> !(e.getEnd().isBefore(from) || e.getStart().isAfter(to)))
            .collect(Collectors.toList());
  }

  public boolean isBusy(LocalDateTime time) {
    if (currentCalendar == null) {
      throw new IllegalStateException("No active calendar selected.");
    }

    return currentCalendar.getEvents().stream()
            .anyMatch(e -> !time.isBefore(e.getStart()) && !time.isAfter(e.getEnd()));
  }

  @Override
  public List<String> getCalendarNames() {
    List<String> calendarNames = new ArrayList<>(calendars.keySet());
    return calendarNames;
  }
}
