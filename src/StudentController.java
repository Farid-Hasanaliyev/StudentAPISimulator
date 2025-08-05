import java.util.Scanner;

public class StudentController {
    private final StudentService service = new StudentService();
    private final Scanner scanner = new Scanner(System.in);

    public void run() {
        while (true) {
            printMenu();
            int choice = readInt("Choose an option: ");
            switch (choice) {
                case 1: handleAdd();        break;
                case 2: handleListAll();    break;
                case 3: handleViewById();   break;
                case 0:
                    System.out.println("Exiting Student API Simulator.");
                    return;
                default:
                    System.out.println("Invalid option; please try again.");
            }
        }
    }

    private void printMenu() {
        System.out.println("\n--- Student API Simulator ---");
        System.out.println("1. POST /students     -> Add new student");
        System.out.println("2. GET /students      -> View all students");
        System.out.println("3. GET /students/{id} -> View student by ID");
        System.out.println("0. Exit");
    }

    private void handleAdd() {
        try {
            int id   = readInt("Enter student ID: ");
            System.out.print("Enter name: ");
            String name = scanner.nextLine().trim();
            int age  = readInt("Enter age: ");
            service.addStudent(id, name, age);
            System.out.println("Student added successfully!");
        } catch (IllegalArgumentException ex) {
            System.out.println("Error: " + ex.getMessage());
        }
    }

    private void handleListAll() {
        Student[] all = service.getAllStudents();
        System.out.println("\nAll students:");
        boolean any = false;
        for (Student s : all) {
            if (s != null) {
                System.out.println(" - " + s);
                any = true;
            }
        }
        if (!any) {
            System.out.println(" (no students found)");
        }
    }

    private void handleViewById() {
        int id = readInt("Enter student ID to view: ");
        Student s = service.getStudentById(id);
        if (s != null) {
            System.out.println("Found: " + s);
        } else {
            System.out.println("No student with ID " + id);
        }
    }

    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                int val = Integer.parseInt(scanner.nextLine().trim());
                return val;
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid integer.");
            }
        }
    }
}