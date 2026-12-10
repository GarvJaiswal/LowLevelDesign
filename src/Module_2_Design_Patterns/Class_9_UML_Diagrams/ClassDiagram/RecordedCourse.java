package Module_2_Design_Patterns.Class_9_UML_Diagrams.ClassDiagram;

/** Generalization: RecordedCourse ───▷ Course. */
public class RecordedCourse extends Course {
    private final int duration;

    public RecordedCourse(String title, int duration) {
        super(title);
        this.duration = duration;
    }

    public void playRecording() {
        System.out.println("  Playing recording '" + getTitle() + "' (" + duration + " min)");
    }
}
