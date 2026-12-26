/**
 * Author: Zachary Gunn
 * Project: Time Interval Tool
 * Date: March 2026
 * Description: Generic immutable interval class for any Comparable type.
 */
public class Interval<T extends Comparable<T>> {

    private final T start;
    private final T end;

    public Interval(T start, T end) {
        if (start == null || end == null) {
            throw new IllegalArgumentException("Start and end cannot be null.");
        }
        if (start.compareTo(end) > 0) {
            throw new IllegalArgumentException("Start must be <= end.");
        }
        this.start = start;
        this.end = end;
    }

    public boolean within(T value) {
        return value.compareTo(start) >= 0 && value.compareTo(end) <= 0;
    }

    public boolean subinterval(Interval<T> other) {
        return other.start.compareTo(this.start) >= 0 &&
                other.end.compareTo(this.end) <= 0;
    }

    public boolean overlaps(Interval<T> other) {
        T maxStart = (this.start.compareTo(other.start) >= 0) ? this.start : other.start;
        T minEnd = (this.end.compareTo(other.end) <= 0) ? this.end : other.end;
        return maxStart.compareTo(minEnd) <= 0;
    }

    public T getStart() { return start; }
    public T getEnd() { return end; }
}