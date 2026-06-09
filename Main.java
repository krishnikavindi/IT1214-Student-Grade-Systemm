import java.util.ArrayList;
import java.util.Scanner;

public class Main {

private static ArrayList<Student> studentList = new ArrayList<>();
private static Scanner scanner = new Scanner(System.in);

public static void main(String[] args) {
int choice;

do {
System.out.println("\n--- Student Grade Management System ---");
System.out.println("1. Add a Student");
System.out.println("2. Display All Students");
System.out.println("3. Search for a Student by ID");
System.out.println("4. Calculate and Display Average Mark");
System.out.println("5. Exit");
System.out.print("Enter your choice (1-5): ");

choice = scanner.nextInt();
scanner.nextLine(); 

switch (choice) {
case 1:
addStudent();
break;
case 2:
displayAllStudents();
break;
case 3:
searchStudentById();
break;
case 4:
calculateAverageMark();
break;
case 5:
System.out.println("Exiting the program. Thank you!");
break;
default:
System.out.println("Invalid choice! Please enter a number between 1 and 5.");
}
} while (choice != 5);
}

private static void addStudent() {
System.out.print("Enter Student ID: ");
String id = scanner.nextLine();
System.out.print("Enter Student Name: ");
String name = scanner.nextLine();
System.out.print("Enter Marks: ");
double marks = scanner.nextDouble();

Student newStudent = new Student(id, name, marks);
studentList.add(newStudent);
System.out.println("Student added successfully!");
}

private static void displayAllStudents() {
if (studentList.isEmpty()) {
System.out.println("No student records found!");
return;
}

System.out.println("\n--- All Student Records ---");
System.out.printf("%-15s %-20s %-10s\n", "Student ID", "Name", "Marks");
System.out.println("------------------------------------------------");
for (Student s : studentList) {
System.out.printf("%-15s %-20s %-10.2f\n", s.getStudentId(), s.getStudentName(), s.getMarks());
}
}

private static void searchStudentById() {
if (studentList.isEmpty()) {
System.out.println("No student records found!");
return;
}

System.out.print("Enter Student ID to search: ");
String searchId = scanner.nextLine();
boolean found = false;

for (Student s : studentList) {
if (s.getStudentId().equalsIgnoreCase(searchId)) {
System.out.println("\nStudent Found:");
System.out.println("ID: " + s.getStudentId());
System.out.println("Name: " + s.getStudentName());
System.out.println("Marks: " + s.getMarks());
found = true;
break;
}
}

if (!found) {
System.out.println("Student with ID " + searchId + " not found.");
}
}

private static void calculateAverageMark() {
if (studentList.isEmpty()) {
System.out.println("No student records to calculate average!");
return;
}

double totalMarks = 0;
for (Student s : studentList) {
totalMarks += s.getMarks();
}

double average = totalMarks / studentList.size();
System.out.printf("\nTotal Students: %d\n", studentList.size());
System.out.printf("Average Mark: %.2f\n", average);
}
}