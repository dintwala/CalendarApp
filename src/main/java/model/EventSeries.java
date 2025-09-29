package model;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

public class EventSeries {
  private final List<Event> events;

  public EventSeries(Event prototype, List<DayOfWeek> days, int repeatCount) {
    events = new ArrayList<>();
    LocalDateTime curr = prototype.getStart();
    int created = 0;

    while (created < repeatCount) {
      if (days.contains(curr.getDayOfWeek())) {
        LocalDateTime end = curr.plusMinutes(ChronoUnit.MINUTES.between(
                prototype.getStart(), prototype.getEnd()));
        events.add(new Event.Builder(prototype.getSubject(), curr, end).build());
        created++;
      }
      curr = curr.plusDays(1);
    }
  }

  public EventSeries(Event prototype, List<DayOfWeek> days, LocalDate untilDate) {
    events = new ArrayList<>();
    LocalDateTime curr = prototype.getStart();

    while (!curr.toLocalDate().isAfter(untilDate)) {
      if (days.contains(curr.getDayOfWeek())) {
        LocalDateTime end = curr.plusMinutes(ChronoUnit.MINUTES.between(
                prototype.getStart(), prototype.getEnd()));
        events.add(new Event.Builder(prototype.getSubject(), curr, end).build());
      }
      curr = curr.plusDays(1);
    }
  }

  public List<Event> getEvents() {
    return events;
  }
}
