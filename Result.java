import java.util.Scanner;

public class Result extends Exam {
    private int obtainedMarks;
    private String remarks;

    public Result(Scanner sc) throws SchoolDataException {
        super(sc);

        System.out.print("Enter obtainedMarks (integer ≥ 0): ");
        if (!sc.hasNextInt()) throw new SchoolDataException("obtainedMarks must be an integer.");
        this.obtainedMarks = sc.nextInt();
        sc.nextLine();
        if (this.obtainedMarks < 0) throw new SchoolDataException("obtainedMarks must be ≥ 0");

        System.out.print("Enter remarks (not empty): ");
        this.remarks = sc.nextLine().trim();
        if (this.remarks.isEmpty()) throw new SchoolDataException("remarks cannot be empty");
    }

    // Getters & setters
    public int getObtainedMarks() { return obtainedMarks; }
    public void setObtainedMarks(int obtainedMarks) { this.obtainedMarks = obtainedMarks; }

    public String getRemarks() { return remarks; }
    public void setRemarks(String remarks) { this.remarks = remarks; }
}
