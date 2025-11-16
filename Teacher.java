import java.util.Scanner;

public class Teacher extends Department {
    private String teacherName;
    private String subject;
    private String teacherEmail;
    private String phone;

    public Teacher(Scanner sc) throws SchoolDataException {
        super(sc);

        System.out.print("Enter teacherName: ");
        this.teacherName = sc.nextLine().trim();
        if (this.teacherName.isEmpty())
            throw new SchoolDataException("teacherName cannot be empty");

        System.out.print("Enter subject: ");
        this.subject = sc.nextLine().trim();
        if (this.subject.isEmpty())
            throw new SchoolDataException("subject cannot be empty");

        System.out.print("Enter teacherEmail: ");
        this.teacherEmail = sc.nextLine().trim();
        if (!this.teacherEmail.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            throw new SchoolDataException("Invalid teacherEmail format.");
        }

        System.out.print("Enter phone (10 digits): ");
        this.phone = sc.nextLine().trim();
        if (!this.phone.matches("\\d{10}")) {
            throw new SchoolDataException("Teacher phone must be 10 digits.");
        }
    }

    // Getters & setters
    public String getTeacherName() {
        return teacherName;
    }
    public void setTeacherName(String teacherName) {
        this.teacherName = teacherName;
    }
    public String getSubject() {
        return subject;
    }
    public void setSubject(String subject) {
        this.subject = subject;
    }
    public String getTeacherEmail() {
        return teacherEmail;
    }
    public void setTeacherEmail(String teacherEmail) {
        this.teacherEmail = teacherEmail;
    }
    public String getPhone() {
        return phone;
    }
    public void setPhone(String phone) {
        this.phone = phone;
    }
}
