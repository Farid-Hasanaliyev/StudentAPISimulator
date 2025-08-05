public class StudentService {
    private final StudentDao dao = new StudentDao();

    public void addStudent(int id, String name, int age) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID must be positive.");
        }
        if (age <= 0) {
            throw new IllegalArgumentException("Age must be greater than 0.");
        }
        if (dao.findById(id) != null) {
            throw new IllegalArgumentException("Student with ID " + id + " already exists.");
        }
        dao.save(new Student(id, name, age));
    }

    public Student[] getAllStudents() {
        return dao.findAll();
    }

    public Student getStudentById(int id) {
        return dao.findById(id);
    }
}