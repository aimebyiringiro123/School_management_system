import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.println("=== Enter School Management Data ===");
            StudentRecord record = new StudentRecord(sc);

            System.out.println("\n=== Summary ===");
            System.out.println("ID: " + record.getId());
            System.out.println("Created: " + record.getCreatedDate());
            System.out.println("Updated: " + record.getUpdatedDate());
            System.out.println("School: " + record.getSchoolName());
            System.out.println("Address: " + record.getAddress());
            System.out.println("School phone: " + record.getPhoneNumber());
            System.out.println("School email: " + record.getEmail());
            System.out.println("Department: " + record.getDepartmentName() + " (" + record.getDepartmentCode() + ")");
            System.out.println("Teacher: " + record.getTeacherName() + " | Subject: " + record.getSubject());
            System.out.println("Teacher email: " + record.getTeacherEmail() + " | Teacher phone: " + record.getPhone());
            System.out.println("Student: " + record.getStudentName() + " | Roll: " + record.getRollNumber() + " | Grade: " + record.getGrade());
            System.out.println("Student contact: " + record.getContactNumber());
            System.out.println("Course: " + record.getCourseName() + " (" + record.getCourseCode() + ") - Credits: " + record.getCreditHours());
            System.out.println("Exam: " + record.getExamName() + " | Max marks: " + record.getMaxMarks() + " | Date: " + record.getExamDate());
            System.out.println("Obtained marks: " + record.getObtainedMarks() + " | Remarks: " + record.getRemarks());
            System.out.println("Tuition fee: " + record.getTuitionFee() + " | Exam fee: " + record.getExamFee() + " | Total fee: " + record.getTotalFee());
            System.out.printf("AverageMarks: %.2f%%\n", record.getAverageMarks());

        } catch (SchoolDataException ex) {
            System.err.println("Input error: " + ex.getMessage());
        } finally {
            sc.close();
        }
    }
}
