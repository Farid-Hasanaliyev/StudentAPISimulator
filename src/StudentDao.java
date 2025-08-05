public class StudentDao {
    private static final int MAX_STUDENTS = 10;
    private final Student[] students = new Student[MAX_STUDENTS];

    public void save(Student student) {
        for (int i = 0; i < students.length; i++) {
            if (students[i] == null) {
                students[i] = student;
                return;
            }
        }
        throw new RuntimeException("Student storage is full (max " + MAX_STUDENTS + ")");
    }

    public Student[] findAll() {
        return students;
    }

    public Student findById(int id) {
        for (Student s : students) {
            if (s != null && s.getId() == id) {
                return s;
            }
        }
        return null;
    }
}