import javax.swing.*;
import java.awt.*;

public class TimeIntervalTool extends JFrame {

    private JTextField start1Field, end1Field, start2Field, end2Field, checkField;
    private JTextArea output;

    public TimeIntervalTool() {
        setTitle("Interval & Time Comparison Tool");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(7, 2));

        // Interval 1
        add(new JLabel("Interval 1 Start (HH:MM AM):"));
        start1Field = new JTextField();
        add(start1Field);

        add(new JLabel("Interval 1 End (HH:MM AM):"));
        end1Field = new JTextField();
        add(end1Field);

        // Interval 2
        add(new JLabel("Interval 2 Start (optional):"));
        start2Field = new JTextField();
        add(start2Field);

        add(new JLabel("Interval 2 End (optional):"));
        end2Field = new JTextField();
        add(end2Field);

        // Time to check
        add(new JLabel("Time to Check (HH:MM AM):"));
        checkField = new JTextField();
        add(checkField);

        // Buttons
        JButton compareBtn = new JButton("Compare Intervals");
        JButton checkBtn = new JButton("Check Time");

        add(compareBtn);
        add(checkBtn);

        // Output area
        output = new JTextArea();
        output.setEditable(false);
        add(new JScrollPane(output));

        // Button actions
        compareBtn.addActionListener(e -> compareIntervals());
        checkBtn.addActionListener(e -> checkTime());
    }

    private void compareIntervals() {
        output.setText("");

        try {
            Time s1 = new Time(start1Field.getText());
            Time e1 = new Time(end1Field.getText());
            Interval<Time> interval1 = new Interval<>(s1, e1);

            // If Interval 2 is empty, only show Interval 1
            if (start2Field.getText().trim().isEmpty() ||
                    end2Field.getText().trim().isEmpty()) {

                output.append("Interval 1 created successfully.\n");
                return;
            }

            Time s2 = new Time(start2Field.getText());
            Time e2 = new Time(end2Field.getText());
            Interval<Time> interval2 = new Interval<>(s2, e2);

            output.append("Intervals compared:\n");

            if (interval1.overlaps(interval2)) {
                output.append("Intervals overlap.\n");
            } else {
                output.append("Intervals do NOT overlap.\n");
            }

            if (interval1.subinterval(interval2)) {
                output.append("Interval 2 is inside Interval 1.\n");
            } else if (interval2.subinterval(interval1)) {
                output.append("Interval 1 is inside Interval 2.\n");
            }

        } catch (Exception ex) {
            output.append("Error: " + ex.getMessage() + "\n");
        }
    }

    private void checkTime() {
        output.setText("");

        try {
            Time s1 = new Time(start1Field.getText());
            Time e1 = new Time(end1Field.getText());
            Interval<Time> interval1 = new Interval<>(s1, e1);

            if (checkField.getText().trim().isEmpty()) {
                output.append("Error: Please enter a time to check.\n");
                return;
            }

            Time t = new Time(checkField.getText());

            if (interval1.within(t)) {
                output.append(t + " IS within Interval 1.\n");
            } else {
                output.append(t + " is NOT within Interval 1.\n");
            }

        } catch (Exception ex) {
            output.append("Error: " + ex.getMessage() + "\n");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TimeIntervalTool().setVisible(true));
    }
}