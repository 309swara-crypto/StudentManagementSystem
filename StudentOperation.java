
import java.util.ArrayList;
import java.util.Scanner;

public class StudentOperation {

    private static ArrayList<Student> students = new ArrayList<>();
    private static ArrayList<Teacher> teachers = new ArrayList<>();
    private static ArrayList<Report> reports = new ArrayList<>();

    private static int reportId = 1;

    // ADD STUDENT
    public static void addStudent(Scanner sc) {

        System.out.print("Enter Roll No: ");
        int rollno = sc.nextInt();
        sc.nextLine();

        if (findByRollno(rollno) != null) {
            System.out.println("Student already exists.");
            return;
        }

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Marks: ");
        double marks = sc.nextDouble();
        sc.nextLine();

        Student student = new Student(rollno, name, marks);

        students.add(student);

        System.out.println("Student added successfully.");
    }

    // FIND STUDENT
    public static void findStudent(Scanner sc) {

        System.out.print("Enter Roll No to search: ");
        int rollno = sc.nextInt();

        Student s = findByRollno(rollno);

        if (s != null) {

            System.out.println(s);

            for (Report r : reports) {

                if (r.getStudent().getRollno() == rollno) {
                    System.out.println(r);
                }
            }

        } else {

            System.out.println("Student not found.");
        }
    }

    // REMOVE STUDENT
    public static void removeStudent(Scanner sc) {

        System.out.print("Enter Roll No to remove: ");
        int rollno = sc.nextInt();

        Student s = findByRollno(rollno);

        if (s != null) {

            students.remove(s);

            reports.removeIf(r ->
                r.getStudent().getRollno() == rollno
            );

            System.out.println("Student removed successfully.");

        } else {

            System.out.println("Student not found.");
        }
    }

    // FIND STUDENT BY ROLL NUMBER
    private static Student findByRollno(int rollno) {

        for (Student s : students) {

            if (s.getRollno() == rollno) {
                return s;
            }
        }

        return null;
    }

    // ADD REPORT
    public static void addReport(Scanner sc) {

        System.out.print("Enter Student Roll No: ");
        int rollno = sc.nextInt();
        sc.nextLine();

        Student student = findByRollno(rollno);

        if (student == null) {

            System.out.println("Student not found. Add student first.");
            return;
        }

        System.out.print("Enter Grade: ");
        String grade = sc.nextLine();

        System.out.print("Enter Remarks: ");
        String remarks = sc.nextLine();

        Report report = new Report(
            reportId++, student, grade, remarks
        );

        reports.add(report);

        System.out.println("Report added successfully.");
    }

    // VIEW REPORTS
    public static void viewReports() {

        if (reports.isEmpty()) {

            System.out.println("No reports available.");
            return;
        }

        System.out.println("----- STUDENT REPORTS -----");

        for (Report r : reports) {

            System.out.println(r);
            System.out.println("--------------------------");
        }
    }

    // ADD TEACHER
    public static void addTeacher(Scanner sc) {

        System.out.print("Enter Teacher ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (findByTeacherId(id) != null) {

            System.out.println("Teacher ID already exists.");
            return;
        }

        System.out.print("Enter Teacher Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Teacher Subject: ");
        String subject = sc.nextLine();

        Teacher teacher = new Teacher(id, name, subject);

        teachers.add(teacher);

        System.out.println("Teacher added successfully.");
    }

    // FIND TEACHER
    public static void findTeacher(Scanner sc) {

        System.out.print("Enter Teacher ID to search: ");
        int id = sc.nextInt();

        Teacher t = findByTeacherId(id);

        if (t != null) {

            System.out.println("----- TEACHER DETAILS -----");
            System.out.println(t);

        } else {

            System.out.println("Teacher not found.");
        }
    }

    // REMOVE TEACHER
    public static void removeTeacher(Scanner sc) {

        System.out.print("Enter Teacher ID to remove: ");
        int id = sc.nextInt();

        Teacher t = findByTeacherId(id);

        if (t != null) {

            teachers.remove(t);

            System.out.println("Teacher removed successfully.");

        } else {

            System.out.println("Teacher not found.");
        }
    }

    // FIND TEACHER BY ID
    private static Teacher findByTeacherId(int id) {

        for (Teacher t : teachers) {

            if (t.getTeacherId() == id) {
                return t;
            }
        }

        return null;
    }

    // VIEW TEACHERS
    public static void viewTeachers() {

        if (teachers.isEmpty()) {

            System.out.println("No teachers available.");
            return;
        }

        System.out.println("----- TEACHER DETAILS -----");

        for (Teacher t : teachers) {

            System.out.println(t);
            System.out.println("--------------------------");
        }
    }
}
