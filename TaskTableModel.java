package App3;

import javax.swing.table.DefaultTableModel;

public class TaskTableModel extends DefaultTableModel {

    private static final String[] COLUMNS = {
        "Title", "Description", "Due Date", "Priority", "Status"
    };

    public TaskTableModel() {
        super(COLUMNS, 0);
    }

    @Override
    public boolean isCellEditable(int row, int column) {
        return false;
    }

    public void addTask(Task task) {
        addRow(task.toRow());
    }

    public void updateTask(int row, Task task) {
        setValueAt(task.getTitle(),       row, 0);
        setValueAt(task.getDescription(), row, 1);
        setValueAt(task.getDueDate(),     row, 2);
        setValueAt(task.getPriority(),    row, 3);
        setValueAt(task.getStatus(),      row, 4);
    }

    public Task getTaskAt(int row) {
        return new Task(
            getValueAt(row, 0).toString(),
            getValueAt(row, 1).toString(),
            getValueAt(row, 2).toString(),
            getValueAt(row, 3).toString(),
            getValueAt(row, 4).toString()
        );
    }

    public void setStatus(int row, String status) {
        setValueAt(status, row, 4);
    }

    public String getStatus(int row) {
        return getValueAt(row, 4).toString();
    }

    public String getDueDate(int row) {
        return getValueAt(row, 2).toString();
    }
}
