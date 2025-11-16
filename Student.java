import java.util.Scanner;

public class Student extends Teacher {
    private String studentName;
    private int rollNumber;
    private String grade;
    private String contactNumber;

    public Student(Scanner sc) throws SchoolDataException {
        super(sc);

        System.out.print("Enter studentName: ");
        this.studentName = sc.nextLine().trim();
        if (this.studentName.isEmpty()) throw new SchoolDataException("studentName cannot be empty");

        System.out.print("Enter rollNumber (integer > 0): ");
        if (!sc.hasNextInt()) throw new SchoolDataException("rollNumber must be an integer.");
        this.rollNumber = sc.nextInt();
        sc.nextLine();
        if (this.rollNumber <= 0) throw new SchoolDataException("rollNumber must be > 0");

        System.out.print("Enter grade (not empty): ");
        this.grade = sc.nextLine().trim();
        if (this.grade.isEmpty()) throw new SchoolDataException("grade cannot be empty");

        System.out.print("Enter contactNumber (10 digits): ");
        this.contactNumber = sc.nextLine().trim();
        if (!this.contactNumber.matches("\\d{10}")) {
            throw new SchoolDataException("contactNumber must be 10 digits.");
        }
    }

    // Getters & setters
    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }

    public int getRollNumber() { return rollNumber; }
    public void setRollNumber(int rollNumber) { this.rollNumber = rollNumber; }

    public String getGrade() { return grade; }
    public void setGrade(String grade) { this.grade = grade; }

    public String getContactNumber() { return contactNumber; }
    public void setContactNumber(String contactNumber) { this.contactNumber = contactNumber; }
}
