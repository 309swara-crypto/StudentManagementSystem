
import java.util.Scanner;

public class Execution {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("----- Welcome to Student Management -----");

        while (true) {

            System.out.println("\n----- MAIN MENU -----");
            System.out.println("1. Add Student");
            System.out.println("2. Find Student");
            System.out.println("3. Remove Student");
            System.out.println("4. Add Report");
            System.out.println("5. View Reports");
            System.out.println("6. Add Teacher");
            System.out.println("7. Find Teacher");
            System.out.println("8. Remove Teacher");
            System.out.println("9. View Teachers");
            System.out.println("10. Exit");

            System.out.print("Enter your choice (or 'q' to quit): ");

            String choice = sc.next();

            if (choice.equalsIgnoreCase("q") ||
                choice.equals("10")) {

                System.out.println("Exiting from the system. Goodbye!");
                break;
            }

            switch (choice) {

                case "1":
                    StudentOperation.addStudent(sc);
                    break;

                case "2":
                    StudentOperation.findStudent(sc);
                    break;

                case "3":
                    StudentOperation.removeStudent(sc);
                    break;

                case "4":
                    StudentOperation.addReport(sc);
                    break;

                case "5":
                    StudentOperation.viewReports();
                    break;

                case "6":
                    StudentOperation.addTeacher(sc);
                    break;

                case "7":
                    StudentOperation.findTeacher(sc);
                    break;

                case "8":
                    StudentOperation.removeTeacher(sc);
                    break;

                case "9":
                    StudentOperation.viewTeachers();
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }

        sc.close();
    }
}
