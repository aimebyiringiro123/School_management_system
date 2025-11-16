import java.util.Scanner;

public class Course extends Student {
    private String courseName;
    private String courseCode;
    private int creditHours;

    public Course(Scanner sc) throws SchoolDataException {
        super(sc);

        System.out.print("Enter courseName: ");
        this.courseName = sc.nextLine().trim();
        if (this.courseName.isEmpty()) throw new SchoolDataException("courseName cannot be empty");

        System.out.print("Enter courseCode: ");
        this.courseCode = sc.nextLine().trim();
        if (this.courseCode.isEmpty()) throw new SchoolDataException("courseCode cannot be empty");

        System.out.print("Enter creditHours (integer > 0): ");
        if (!sc.hasNextInt()) throw new SchoolDataException("creditHours must be an integer.");
        this.creditHours = sc.nextInt();
        sc.nextLine();
        if (this.creditHours <= 0) throw new SchoolDataException("creditHours must be > 0");
    }

    // Getters & setters
    public String getCourseName() { return courseName; }
    public void setCourseName(String courseName) { this.courseName = courseName; }

    public String getCourseCode() { return courseCode; }
    public void setCourseCode(String courseCode) { this.courseCode = courseCode; }

    public int getCreditHours() { return creditHours; }
    public void setCreditHours(int creditHours) { this.creditHours = creditHours; }
}
