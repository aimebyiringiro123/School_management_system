import java.util.Scanner;

public class StudentRecord extends Fee {
    private double averageMarks;

    public StudentRecord(Scanner sc) throws SchoolDataException {
        super(sc);
        // calculate average at construction time
        this.averageMarks = calculateAverageMarks();
    }

    // formula: (obtainedMarks / maxMarks) * 100
    public double calculateAverageMarks() {
        int max = getMaxMarks();
        if (max == 0) return 0.0;
        return (getObtainedMarks() / (double) max) * 100.0;
    }

    public double getAverageMarks() {
        return averageMarks;
    }
    public void setAverageMarks(double averageMarks) {
        this.averageMarks = averageMarks;
    }
}
