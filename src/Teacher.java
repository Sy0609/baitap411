public class Teacher {
    String fullName;
    String email;
    String id;
    String title;

    public Teacher(String fullName, String email, String id, String title) {
        this.fullName = fullName;
        this.email = email;
        this.id = id;
        this.title = title;
    }

    @Override
    public String toString() {
        return "Teacher: " + title + " " + fullName;
    }
}
