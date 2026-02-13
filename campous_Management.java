import java.util.*;

/* ---------- BASE CLASSES ---------- */

class Student {
    int id;
    String name;
    String course;
    double feesPaid;
    int attendance;
    int marks;

    Student(int id, String name, String course) {
        this.id = id;
        this.name = name;
        this.course = course;
        this.feesPaid = 0;
        this.attendance = 0;
        this.marks = 0;
    }
}

class Faculty {
    int id;
    String name;
    String subject;

    Faculty(int id, String name, String subject) {
        this.id = id;
        this.name = name;
        this.subject = subject;
    }
}

class Course {
    int id;
    String name;
    double fees;

    Course(int id, String name, double fees) {
        this.id = id;
        this.name = name;
        this.fees = fees;
    }
}

/* ---------- MAIN SYSTEM ---------- */

public class campous_Management {

    static Scanner sc = new Scanner(System.in);

    static ArrayList<Student> students = new ArrayList<>();
    static ArrayList<Faculty> facultyList = new ArrayList<>();
    static ArrayList<Course> courses = new ArrayList<>();

    /* ---------- LOGIN ---------- */
    static void login() {
        System.out.println("1. Admin");
        System.out.println("2. Student");
        System.out.println("3. Faculty");
        int choice = sc.nextInt();

        switch (choice) {
            case 1 -> adminMenu();
            case 2 -> studentMenu();
            case 3 -> facultyMenu();
            default -> System.out.println("Invalid Login");
        }
    }

    /* ---------- ADMIN ---------- */
    static void adminMenu() {
        while (true) {
            System.out.println("\n--- ADMIN MENU ---");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Add Faculty");
            System.out.println("4. View Faculty");
            System.out.println("5. Add Course");
            System.out.println("6. View Courses");
            System.out.println("7. Logout");

            int ch = sc.nextInt();

            switch (ch) {
                case 1 -> addStudent();
                case 2 -> viewStudents();
                case 3 -> addFaculty();
                case 4 -> viewFaculty();
                case 5 -> addCourse();
                case 6 -> viewCourses();
                case 7 -> {
                    return;
                }
                default -> System.out.println("Invalid choice");
            }
        }
    }

    /* ---------- STUDENT ---------- */
    static void studentMenu() {
        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();

        Student s = findStudent(id);
        if (s == null) {
            System.out.println("Student not found");
            return;
        }

        System.out.println("\nName: " + s.name);
        System.out.println("Course: " + s.course);
        System.out.println("Attendance: " + s.attendance + "%");
        System.out.println("Fees Paid: " + s.feesPaid);
        System.out.println("Marks: " + s.marks);
    }

    /* ---------- FACULTY ---------- */
    static void facultyMenu() {
        System.out.println("\n--- FACULTY MENU ---");
        System.out.println("1. Mark Attendance");
        System.out.println("2. Enter Marks");
        int ch = sc.nextInt();

        if (ch == 1)
            markAttendance();
        else if (ch == 2)
            enterMarks();
    }

    /* ---------- FUNCTIONS ---------- */

    static void addStudent() {
        System.out.print("ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("Course: ");
        String course = sc.nextLine();

        students.add(new Student(id, name, course));
        System.out.println("Student Added");
    }

    static void addFaculty() {
        System.out.print("ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("Subject: ");
        String subject = sc.nextLine();

        facultyList.add(new Faculty(id, name, subject));
        System.out.println("Faculty Added");
    }

    static void addCourse() {
        System.out.print("Course ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Course Name: ");
        String name = sc.nextLine();

        System.out.print("Fees: ");
        double fees = sc.nextDouble();

        courses.add(new Course(id, name, fees));
        System.out.println("Course Added");
    }

    static void viewStudents() {
        for (Student s : students) {
            System.out.println(s.id + " " + s.name + " " + s.course);
        }
    }

    static void markAttendance() {
        System.out.print("Student ID: ");
        int id = sc.nextInt();

        Student s = findStudent(id);
        if (s != null) {
            System.out.print("Attendance %: ");
            s.attendance = sc.nextInt();
            System.out.println("Attendance Updated");
        }
    }

    static void enterMarks() {
        System.out.print("Student ID: ");
        int id = sc.nextInt();

        Student s = findStudent(id);
        if (s != null) {
            System.out.print("Marks: ");
            s.marks = sc.nextInt();
            System.out.println("Marks Updated");
        }
    }

    static Student findStudent(int id) {
        for (Student s : students)
            if (s.id == id)
                return s;
        return null;
    }

    /* ---------- MAIN ---------- */
    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== CAMPUS MANAGEMENT SYSTEM =====");
            login();
        }
    }

    static void viewFaculty() {
        if (facultyList.isEmpty()) {
            System.out.println("No faculty records found.");
            return;
        }

        System.out.println("\n--- Faculty List ---");
        for (Faculty f : facultyList) {
            System.out.println(
                    "ID: " + f.id +
                            ", Name: " + f.name +
                            ", Subject: " + f.subject);
        }
    }

    static void viewCourses() {
        if (courses.isEmpty()) {
            System.out.println("No courses available.");
            return;
        }

        System.out.println("\n--- Course List ---");
        for (Course c : courses) {
            System.out.println(
                    "ID: " + c.id +
                            ", Course: " + c.name +
                            ", Fees: " + c.fees);
        }
    }

}
