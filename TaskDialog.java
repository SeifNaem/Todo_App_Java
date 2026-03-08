package App3;

import javax.swing.*;
import java.awt.*;

public class TaskDialog {

    private static final String[] PRIORITIES = { "High", "Medium", "Low" };
    private static final String[] STATUSES   = { "Pending", "In-progress", "Done" };


    public static Task show(Component parent, Task existing) {

        String dialogTitle = (existing == null) ? "Add Task" : "Edit Task";

        JTextField titleField = new JTextField(existing != null ? existing.getTitle() : "");
        JTextField descField  = new JTextField(existing != null ? existing.getDescription() : "");
        JTextField dueField   = new JTextField(existing != null ? existing.getDueDate() : "2026-03-05 18:30");

        JComboBox<String> priorityBox = new JComboBox<>(PRIORITIES);
        JComboBox<String> statusBox   = new JComboBox<>(STATUSES);

        if (existing != null) {
            priorityBox.setSelectedItem(existing.getPriority());
            statusBox.setSelectedItem(existing.getStatus());
        }

        Object[] fields = {
            "Title:",                        titleField,
            "Description:",                  descField,
            "Due Date (yyyy-MM-dd HH:mm):", dueField,
            "Priority:",                     priorityBox,
            "Status:",                       statusBox
        };

        int result = JOptionPane.showConfirmDialog(
            parent, fields, dialogTitle, JOptionPane.OK_CANCEL_OPTION
        );

        if (result != JOptionPane.OK_OPTION) return null;

        return new Task(
            titleField.getText(),
            descField.getText(),
            dueField.getText(),
            (String) priorityBox.getSelectedItem(),
            (String) statusBox.getSelectedItem()
        );
    }
}
