import java.util.ArrayList;
import java.util.Scanner;

public class GradeManagementSystem {
    // List to store Student objects dynamically
    private static ArrayList<Student> studentList = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;

        do {
            displayMenu();
            System.out.print("Enter your choice (1-5): ");
            
            // Input validation for integer choice
            while (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Please enter a number between 1 and 5.");
                scanner.next(); 
                displayMenu();
            }
            choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline leftover

            System.out.println(); // Formatting space
            
            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    viewAllStudents();
                    break;
                case 3:
                    searchStudent();
                    break;
                case 4:
                    calculateAverage();
                    break;
                case 5:
                    System.out.println("Exiting System. Thank you!");
                    break;
                default:
                    System.out.println("Invalid choice! Please select a valid option.");
            }
            System.out.println(); // Formatting space
        } while (choice != 5);
    }

    // Displays the console menu UI
    private static void displayMenu() {
        System.out.println("=========================================");
        System.out.println("    STUDENT GRADE MANAGEMENT SYSTEM      ");
        System.out.println("=========================================");
        System.out.println("1. Add New Student Record");
        System.out.println("2. View All Student Records");
        System.out.println("3. Search Student by ID");
        System.out.println("4. Calculate Average Marks");
        System.out.println("5. Exit");
        System.out.println("=========================================");
    }

    // Feature 1: Add a new student record
    private static void addStudent() {
        System.out.println("--- Add New Student ---");
        System.out.print("Enter Student ID: ");
        String id = scanner.nextLine().trim();

        // Optional check for duplicates
        for (Student s : studentList) {
            if (s.getStudentId().equalsIgnoreCase(id)) {
                System.out.println("Error: A student with this ID already exists.");
                return;
            }
        }

        System.out.print("Enter Student Name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Enter Student Marks: ");
        while (!scanner.hasNextDouble()) {
            System.out.println("Invalid entry. Marks must be a number.");
            System.out.print("Enter Student Marks: ");
            scanner.next();
        }
        double marks = scanner.nextDouble();
        
        // Validate score range
        if (marks < 0 || marks > 100) {
            System.out.println("Error: Marks should be between 0 and 100. Record not saved.");
            return;
        }

        // Instantiating object and adding to array list
        studentList.add(new Student(id, name, marks));
        System.out.println("Student record added successfully!");
    }

    // Feature 2: View all existing records
    private static void viewAllStudents() {
        System.out.println("--- All Student Records ---");
        if (studentList.isEmpty()) {
            System.out.println("No records found in the system.");
            return;
        }
        for (Student s : studentList) {
            System.out.println(s);
        }
    }

    // Feature 3: Search for a specific student using ID
    private static void searchStudent() {
        System.out.println("--- Search Student ---");
        if (studentList.isEmpty()) {
            System.out.println("No records available to search.");
            return;
        }

        System.out.print("Enter Student ID to search: ");
        String searchId = scanner.nextLine().trim();
        boolean found = false;

        for (Student s : studentList) {
            if (s.getStudentId().equalsIgnoreCase(searchId)) {
                System.out.println("\nRecord Found:");
                System.out.println(s);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Student with ID '" + searchId + "' not found.");
        }
    }

    // Feature 4: Calculate system wide average marks
    private static void calculateAverage() {
        System.out.println("--- System Class Average ---");
        if (studentList.isEmpty()) {
            System.out.println("No student records available to compute an average.");
            return;
        }

        double totalMarks = 0;
        for (Student s : studentList) {
            totalMarks += s.getMarks();
        }

        double average = totalMarks / studentList.size();
        System.out.printf("Total Students: %d\n", studentList.size());
        System.out.printf("Class Average Marks: %.2f\n", average);
    }
}