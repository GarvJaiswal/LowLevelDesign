package Module_2_Design_Patterns.Class_9_UML_Diagrams.ClassDiagram;

import java.time.LocalDateTime;

/** Generalization: LiveCourse ───▷ Course (solid line, hollow triangle at Course). */
public class LiveCourse extends Course {
    private final LocalDateTime scheduledAt;

    public LiveCourse(String title, LocalDateTime scheduledAt) {
        super(title);
        this.scheduledAt = scheduledAt;
    }

    public void startLive() {
        System.out.println("  Live class '" + getTitle() + "' started (scheduled for " + scheduledAt + ")");
    }
}
