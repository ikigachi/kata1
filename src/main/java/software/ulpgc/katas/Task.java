package software.ulpgc.katas;

public record Task(String title, boolean completed) {
    public Task {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Task title is required.");
        }
    }

    public String status() {
        return completed ? "Completed" : "Pending";
    }

    public boolean isCompleted() {
        return completed;
    }
}
