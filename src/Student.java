public class Student {
    String fullName;
    String email;
    String id;

    public Student(String fullName, String email, String id) {
        this.fullName = fullName;
        this.email = email;
        this.id = id;
    }

    @Override
    public String toString() {
        return "Student: " + fullName + " (ID: " + id + ")";
    }
}

