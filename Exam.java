import java.util.Scanner;

public class Exam extends Course {
    private String examName;
    private int maxMarks;
    private String examDate;

    public Exam(Scanner sc) throws SchoolDataException {
        super(sc);

        System.out.print("Enter examName: ");
        this.examName = sc.nextLine().trim();
        if (this.examName.isEmpty()) throw new SchoolDataException("examName cannot be empty");

        System.out.print("Enter maxMarks (integer > 0): ");
        if (!sc.hasNextInt()) throw new SchoolDataException("maxMarks must be an integer.");
        this.maxMarks = sc.nextInt();
        sc.nextLine();
        if (this.maxMarks <= 0) throw new SchoolDataException("maxMarks must be > 0");

        System.out.print("Enter examDate (not empty): ");
        this.examDate = sc.nextLine().trim();
        if (this.examDate.isEmpty()) throw new SchoolDataException("examDate cannot be empty");
    }

    // Getters & setters
    public String getExamName() { return examName; }
    public void setExamName(String examName) { this.examName = examName; }

    public int getMaxMarks() { return maxMarks; }
    public void setMaxMarks(int maxMarks) { this.maxMarks = maxMarks; }

    public String getExamDate() { return examDate; }
    public void setExamDate(String examDate) { this.examDate = examDate; }
}
