public class KLTN implements Comparable<KLTN> {
    String title;
    Student student;
    Object supervisor;

    public KLTN(String title, Student student, Object supervisor) {
        this.title = title;
        this.student = student;
        this.supervisor = supervisor;
    }

    @Override
    public int compareTo(KLTN other) {
        return this.title.compareToIgnoreCase(other.title);
    }

    @Override
    public String toString() {
        return "KLTN: " + title + "\n  " + student + "\n  " + supervisor + "\n";
    }
}
