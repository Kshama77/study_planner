import java.time.LocalDate;
import java.time.LocalTime;

public class StudySession {
    private String subject;
    private String topic;
    private LocalDate date;
    private LocalTime time;
    private boolean completed;

    public StudySession(String subject, String topic, LocalDate date, LocalTime time) {
        this.subject = subject;
        this.topic = topic;
        this.date = date;
        this.time = time;
        this.completed = false;
    }

    public String getSubject() { return subject; }
    public String getTopic() { return topic; }
    public LocalDate getDate() { return date; }
    public LocalTime getTime() { return time; }
    public boolean isCompleted() { return completed; }
    public void markCompleted() { completed = true; }

    @Override
    public String toString() {
        return date + " at " + time + " | " + subject + " | " + topic
                + " | " + (completed ? "Completed" : "Planned");
    }
}
