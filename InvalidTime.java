/**
 * Author: Zachary Gunn
 * Project: Time Interval Tool
 * Date: March 2026
 * Description: Checked exception for invalid time values.
 */
public class InvalidTime extends Exception {

    private String message;

    public InvalidTime(String message) {
        super(message);
        this.message = message;
    }

    @Override
    public String getMessage() {
        return message;
    }
}
