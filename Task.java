package App3;

public class Task {

    private String title;
    private String description;
    private String dueDate;
    private String priority;
    private String status;

    public Task(String title, String description, String dueDate,
                String priority, String status) {
        this.title       = title;
        this.description = description;
        this.dueDate     = dueDate;
        this.priority    = priority;
        this.status      = status;
    }

    // Getters
    public String getTitle()       { return title; }
    public String getDescription() { return description; }
    public String getDueDate()     { return dueDate; }
    public String getPriority()    { return priority; }
    public String getStatus()      { return status; }

    // Setters
    public void setTitle(String title)             { this.title = title; }
    public void setDescription(String description) { this.description = description; }
    public void setDueDate(String dueDate)         { this.dueDate = dueDate; }
    public void setPriority(String priority)       { this.priority = priority; }
    public void setStatus(String status)           { this.status = status; }

    public Object[] toRow() {
        return new Object[]{ title, description, dueDate, priority, status };
    }
}
