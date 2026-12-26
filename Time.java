/**
 * Author: Zachary Gunn
 * Project: Time Interval Tool
 * Date: March 2026
 * Description: Immutable time class implementing Comparable.
 */
public class Time implements Comparable<Time> {

    private final int hours;
    private final int minutes;
    private final String meridian;

    // Direct constructor
    public Time(int hours, int minutes, String meridian) throws InvalidTime {
        validate(hours, minutes, meridian);
        this.hours = hours;
        this.minutes = minutes;
        this.meridian = meridian.toUpperCase();
    }

    // String constructor (robust)
    public Time(String timeString) throws InvalidTime {
        if (timeString == null || timeString.trim().isEmpty()) {
            throw new InvalidTime("Time cannot be empty.");
        }

        // Normalize spacing and case
        timeString = timeString.trim().toUpperCase().replaceAll("\\s+", " ");

        // Split into time + meridian
        String[] parts = timeString.split(" ");
        if (parts.length != 2) {
            throw new InvalidTime("Time must be in format HH:MM AM or HH:MM:SS AM.");
        }

        String timePart = parts[0];
        String meridianPart = parts[1];

        // Split HH:MM or HH:MM:SS
        String[] hm = timePart.split(":");
        if (hm.length < 2 || hm.length > 3) {
            throw new InvalidTime("Time must be HH:MM or HH:MM:SS.");
        }

        int h, m;
        try {
            h = Integer.parseInt(hm[0]);
            m = Integer.parseInt(hm[1]);
        } catch (NumberFormatException e) {
            throw new InvalidTime("Hours and minutes must be numeric.");
        }

        // Validate AM/PM
        validate(h, m, meridianPart);

        this.hours = h;
        this.minutes = m;
        this.meridian = meridianPart;
    }

    // Validation
    private void validate(int h, int m, String meridian) throws InvalidTime {
        if (h < 1 || h > 12) {
            throw new InvalidTime("Hours must be between 1 and 12.");
        }
        if (m < 0 || m > 59) {
            throw new InvalidTime("Minutes must be between 0 and 59.");
        }
        if (!(meridian.equals("AM") || meridian.equals("PM"))) {
            throw new InvalidTime("Meridian must be AM or PM.");
        }
    }

    // Convert to minutes since midnight
    private int toMinutesSinceMidnight() {
        int h24 = hours % 12;
        if (meridian.equals("PM")) {
            h24 += 12;
        }
        return h24 * 60 + minutes;
    }

    @Override
    public int compareTo(Time other) {
        return Integer.compare(this.toMinutesSinceMidnight(), other.toMinutesSinceMidnight());
    }

    @Override
    public String toString() {
        return String.format("%02d:%02d %s", hours, minutes, meridian);
    }
}