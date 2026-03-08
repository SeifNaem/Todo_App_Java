package App3;

import App3.TaskTableModel;

import javax.swing.*;
import java.awt.*;

public class SimpleTodoApp extends JFrame {

    private final TaskTableModel model = new TaskTableModel();
    private final JTable         table = new JTable(model);

    public SimpleTodoApp() {
        setTitle("Todo List With Reminder");
        setSize(800, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Layout
        add(new JScrollPane(table), BorderLayout.CENTER);
        add(buildButtonPanel(),     BorderLayout.SOUTH);

        // Start overdue background checker
        new OverdueChecker(model).start();

        setVisible(true);
    }

    // ── Button panel ─────────────────────────────────────────────────────────

    private JPanel buildButtonPanel() {
        JButton addBtn    = new JButton("Add Task");
        JButton editBtn   = new JButton("Edit Task");
        JButton deleteBtn = new JButton("Delete Task");
        JButton doneBtn   = new JButton("Mark Done");

        addBtn   .addActionListener(e -> addTask());
        editBtn  .addActionListener(e -> editTask());
        deleteBtn.addActionListener(e -> deleteTask());
        doneBtn  .addActionListener(e -> markDone());

        JPanel panel = new JPanel();
        panel.add(addBtn);
        panel.add(editBtn);
        panel.add(deleteBtn);
        panel.add(doneBtn);
        return panel;
    }

    // ── Actions ───────────────────────────────────────────────────────────────

    private void addTask() {
        Task task = TaskDialog.show(this, null);
        if (task != null) model.addTask(task);
    }

    private void editTask() {
        int row = table.getSelectedRow();
        if (row == -1) { warn("Select a task first."); return; }

        Task updated = TaskDialog.show(this, model.getTaskAt(row));
        if (updated != null) model.updateTask(row, updated);
    }

    private void deleteTask() {
        int row = table.getSelectedRow();
        if (row == -1) { warn("Select a task first."); return; }
        model.removeRow(row);
    }

    private void markDone() {
        int row = table.getSelectedRow();
        if (row == -1) { warn("Select a task first."); return; }
        model.setStatus(row, "Done");
    }

    // ── Helpers ───────────────────────────────────────────────────────────────

    private void warn(String msg) {
        JOptionPane.showMessageDialog(this, msg);
    }

    // ── Entry point ───────────────────────────────────────────────────────────

    public static void main(String[] args) {
        SwingUtilities.invokeLater(SimpleTodoApp::new);
    }
}
