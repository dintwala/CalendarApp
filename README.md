
---

# Calendar Application – Assignment 5

## Running the Program

To compile and run the program:

### Run in interactive mode:
Where commands are passed and responses are given in realtime.

```bash
--mode interactive
```

### Run in headless mode with a command file:
Where commands are passed in a file, and responses are grouped together and delivered at the end.
```bash
--mode headless (filepath.txt)
```

### Run with .jar file:
Use the .jar file in the res folder of the project.
```bash
java -jar NameOfJARFile.jar
```
---

## Features

### Implemented and Working:

#### Headless/Interactive
* Creating single events with or without time
* Creating recurring events:
    * Repeats on specific weekdays for N times
    * Repeats on specific weekdays until a given date
* Printing events on a specific date or between dates
* Showing user busy/available status at a given time
* Editing:
    * Single events
    * Recurring events from a specific point
    * Entire series of recurring events <- this one works for the majority of the time.
* Error handling for invalid commands
* Headless and interactive modes
* Separate calendars
* Time zones for each calendar
* Ability to switch between calendars
* Ability to copy events between calendars
* Ability to set a main or active calendar

#### GUI
* Create events with times, descriptions, subjects, etc.
* Create new calendars with different time zones, and switch between the two.
* Events are unique to their calendar and do not cross the calendars.
* Easy-to-work GUI with labels, dialog popups for creating events and calendars, and informative text about details of the calendar.
### Does not work:

#### Headless/Interactive
* When events are copied, the timezone of the event does not transfer correctly.

#### GUI
* Ability to create repeating events
* Editing events

---
## Design changes
### CalendarGUIView
A new View class that manages all the different aspects of the GUI View, and ensures that everything is displayed correctly.
### NavigationPanel & EventDialog
Two subclasses in the View directory that supplement the CalendarGUIView. These two classes control creating new events & calendars, and the navigation panel to switch between Months  & Calendars.
### GUIController
A new controller - because the other one, CommandParser, is built to handle the commands in interactive or headless mode. The GUIController handles clicks from the CalendarGUIView view file, and transmits the information to the model for further processing and correct implementation.

## Extra info

* This calendar works (mostly)!