package model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;

/**
 * Mock implementation of CalendarModel for testing purposes.
 */
public class MockCalendarModel implements CalendarModel {

  public final List<Event> createdEvents = new ArrayList<>();
  public final List<EventSeries> createdSeries = new ArrayList<>();
  public final Map<String, String> editedEvents = new HashMap<>();
  public final List<Calendar> createdCalendars = new ArrayList<>();
  public final List<String> calendarNames = new ArrayList<>();
  public final List<String> activeCalendars = new ArrayList<>();
  public final List<String> timeZoneEditedCalendars = new ArrayList<>();
  public final List<CopiedEventRecord> copiedEvents = new ArrayList<>();
  public final List<CopiedDateRecord> copiedDates = new ArrayList<>();
  public final List<CopiedRangeRecord> copiedRanges = new ArrayList<>();

  public boolean busyResponse = false;
  public List<Event> eventsToReturn = new ArrayList<>();

  public LocalDateTime isBusyQueryTime;
  public LocalDate getEventsOnDate;
  public LocalDateTime getRangeStart, getRangeEnd;
  public String currentCalendarName = null;
  public String getTimeZoneValue = "UTC";

  /**
   * Record of a call to copyEvent.
   */
  public static class CopiedEventRecord {
    public final String toCalendar;
    public final String subject;
    public final LocalDateTime originalStart;
    public final LocalDateTime newStart;

    public CopiedEventRecord(String toCalendar, String subject,
                             LocalDateTime originalStart, LocalDateTime newStart) {
      this.toCalendar = toCalendar;
      this.subject = subject;
      this.originalStart = originalStart;
      this.newStart = newStart;
    }
  }

  /**
   * Record of a call to copyEventsOnDate.
   */
  public static class CopiedDateRecord {
    public final String toCalendar;
    public final LocalDate sourceDate;
    public final LocalDate targetDate;

    public CopiedDateRecord(String toCalendar, LocalDate sourceDate, LocalDate targetDate) {
      this.toCalendar = toCalendar;
      this.sourceDate = sourceDate;
      this.targetDate = targetDate;
    }
  }

  /**
   * Record of a call to copyEventsInRange.
   */
  public static class CopiedRangeRecord {
    public final String toCalendar;
    public final LocalDate from;
    public final LocalDate to;
    public final LocalDate newStart;

    public CopiedRangeRecord(String toCalendar, LocalDate from,
                             LocalDate to, LocalDate newStart) {
      this.toCalendar = toCalendar;
      this.from = from;
      this.to = to;
      this.newStart = newStart;
    }
  }

  @Override
  public Calendar getCalendar() {
    return null;
  }

  @Override
  public void createCalendar(Calendar c) {
    createdCalendars.add(c);
  }

  @Override
  public void editCalendarName(String calendarName, String newName) {
    calendarNames.add("Edit: " + calendarName + " -> " + newName);
  }

  @Override
  public Calendar getCalendar(String name) {
    for (Calendar c : createdCalendars) {
      if (c.getName().equals(name)) {
        return c;
      }
    }
    return null;
  }

  @Override
  public void setCurrentCalendar(String name) {
    currentCalendarName = name;
  }

  @Override
  public String getTimeZone(String calendarName) {
    return getTimeZoneValue;
  }

  @Override
  public void editTimeZone(String z, String calendarName) {
    timeZoneEditedCalendars.add(calendarName + ":" + z);
    getTimeZoneValue = z;
  }

  @Override
  public void copyEvent(String toCalendar, String subject,
                        LocalDateTime originalStart, LocalDateTime newStart) {
    copiedEvents.add(new CopiedEventRecord(toCalendar, subject, originalStart, newStart));
  }

  @Override
  public void copyEventsOnDate(String toCalendar, LocalDate sourceDate, LocalDate targetDate) {
    copiedDates.add(new CopiedDateRecord(toCalendar, sourceDate, targetDate));
  }

  @Override
  public void copyEventsInRange(String toCalendar, LocalDate from,
                                LocalDate to, LocalDate newStart) {
    copiedRanges.add(new CopiedRangeRecord(toCalendar, from, to, newStart));
  }

  @Override
  public void setActiveCalendar(String calendarName) {
    activeCalendars.add(calendarName);
  }

  @Override
  public void createEvent(Event e) {
    createdEvents.add(e);
  }

  @Override
  public void createEventSeries(EventSeries s) {
    createdSeries.add(s);
  }

  @Override
  public void editEvent(String scope, String property, String subject,
                        LocalDateTime start, String newValue) {
    editedEvents.put(property, newValue);
  }

  @Override
  public List<Event> getEventsOn(LocalDate date) {
    getEventsOnDate = date;
    return eventsToReturn;
  }

  @Override
  public List<Event> getEventsInRange(LocalDateTime from, LocalDateTime to) {
    getRangeStart = from;
    getRangeEnd = to;
    return eventsToReturn;
  }

  @Override
  public boolean isBusy(LocalDateTime time) {
    isBusyQueryTime = time;
    return busyResponse;
  }

  @Override
  public List<String> getCalendarNames() {
    return List.of();
  }
}
