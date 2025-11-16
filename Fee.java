import java.util.Scanner;

public class Fee extends Result {
    private double tuitionFee;
    private double examFee;
    private double totalFee;

    public Fee(Scanner sc) throws SchoolDataException {
        super(sc);

        System.out.print("Enter tuitionFee (double > 0): ");
        if (!sc.hasNextDouble()) throw new SchoolDataException("tuitionFee must be a number.");
        this.tuitionFee = sc.nextDouble();
        sc.nextLine();
        if (this.tuitionFee <= 0) throw new SchoolDataException("tuitionFee must be > 0");

        System.out.print("Enter examFee (double > 0): ");
        if (!sc.hasNextDouble()) throw new SchoolDataException("examFee must be a number.");
        this.examFee = sc.nextDouble();
        sc.nextLine();
        if (this.examFee <= 0) throw new SchoolDataException("examFee must be > 0");


        this.totalFee = this.examFee + this.tuitionFee;

    }

    // Getters & setters
    public double getTuitionFee() { return tuitionFee; }
    public void setTuitionFee(double tuitionFee) { this.tuitionFee = tuitionFee; }

    public double getExamFee() { return examFee; }
    public void setExamFee(double examFee) { this.examFee = examFee; }

    public double getTotalFee() { return totalFee; }
    public void setTotalFee(double totalFee) { this.totalFee = totalFee; }
}
