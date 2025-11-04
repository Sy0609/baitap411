public class Main {
    public static void main(String[] args) {
        Student s1 = new Student("Nguyen Van A", "a@student.com", "S001");
        Student s2 = new Student("Tran Thi B", "b@student.com", "S002");
        Student s3 = new Student("Le Van C", "c@student.com", "S003");

        Teacher t1 = new Teacher("Pham Minh", "pm@school.edu", "T101", "TS.");
        Advisor a1 = new Advisor("Nguyen Thanh Tu", "nttu@company.vn");

        ListSortable ds = new ListSortable();
        ds.add(new KLTN("Ung dung AI trong giao duc", s1, t1));
        ds.add(new KLTN("Phan tich du lieu lon", s2, a1));
        ds.add(new KLTN("Nhan dang khuon mat", s3, t1));

        ds.sort();
        ds.print();
    }
}
