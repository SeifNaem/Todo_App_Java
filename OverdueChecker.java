package App3;

import javax.swing.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Timer;
import java.util.TimerTask;

public class OverdueChecker {

    private static final DateTimeFormatter FORMATTER =
        DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    private final TaskTableModel model;

    public OverdueChecker(TaskTableModel model) {
        this.model = model;
    }

    /** Starts checking every 60 seconds on a background thread. */
    public void start() {
        Timer timer = new Timer(true); // daemon timer
        timer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                checkAll();
            }
        }, 0, 60_000);
    }

    private void checkAll() {
        for (int i = 0; i < model.getRowCount(); i++) {

            String status = model.getStatus(i);
            if (status.equals("Done")) continue;

            String dueStr = model.getDueDate(i);
            try {
                LocalDateTime due = LocalDateTime.parse(dueStr, FORMATTER);
                if (LocalDateTime.now().isAfter(due)) {
                    final int row = i;
                    SwingUtilities.invokeLater(() -> model.setStatus(row, "OVERDUE"));
                }
            } catch (Exception ignored) {}
        }
    }
}
