# Time Interval Tool

A Java desktop app for comparing time intervals. Enter one or two intervals
(for example, a work shift and a meeting) and the tool reports whether they
overlap, whether one sits inside the other, and whether a given time falls
within an interval.

## Features

- Compare two time intervals for overlap and containment
- Check whether a specific time falls inside an interval
- Input validation with clear error messages (12-hour format, AM/PM)
- Clean Swing GUI — no external dependencies

## Design notes

- `Interval<T extends Comparable<T>>` is a generic, immutable interval class
  that works with any comparable type, not just times.
- `Time` is an immutable value class implementing `Comparable<Time>`, with
  parsing and validation for `HH:MM AM` input.
- `InvalidTime` is a custom checked exception so invalid input is handled
  explicitly instead of crashing the UI.

## Running it

Requires Java 8 or later.

```bash
javac TimeIntervalTool.java Time.java Interval.java InvalidTime.java
java TimeIntervalTool
```

## Example

- Interval 1: 9:00 AM – 5:00 PM
- Interval 2: 1:00 PM – 2:00 PM
- Result: intervals overlap; Interval 2 is inside Interval 1.
- Check 12:30 PM → within Interval 1.

## Author

Zachery Gunn — Computer Science student at UMGC, U.S. Marine Corps veteran.
