public class Student {
    // Encapsulated fields (Private attributes)
    private String studentId;
    private String name;
    private double marks;

    // Constructor
    public Student(String studentId, String name, double marks) {
        this.studentId = studentId;
        this.name = name;
        this.marks = marks;
    }

    // Getters and Setters
    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getMarks() {
        return marks;
    }

    public void setMarks(double marks) {
        this.marks = marks;
    }

    // Convenient method to display data cleanly
    @Override
    public String toString() {
        return String.format("ID: %-10s | Name: %-20s | Marks: %.2f", studentId, name, marks);
    }
}