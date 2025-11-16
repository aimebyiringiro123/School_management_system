import java.util.Scanner;

public class School extends Entity {
    private String schoolName;
    private String address;
    private String phoneNumber;
    private String email;

    public School(Scanner sc) throws SchoolDataException {
        super(sc);

        System.out.print("Enter schoolName: ");
        this.schoolName = sc.nextLine().trim();
        if (this.schoolName.isEmpty())
            throw new SchoolDataException("schoolName cannot be empty");

        System.out.print("Enter address: ");
        this.address = sc.nextLine().trim();
        if (this.address.isEmpty())
            throw new SchoolDataException("address cannot be empty");

        System.out.print("Enter phoneNumber (10 digits): ");
        this.phoneNumber = sc.nextLine().trim();
        if (!this.phoneNumber.matches("\\d{10}")) {
            throw new SchoolDataException("phoneNumber must be 10 digits.");
        }

        System.out.print("Enter email: ");
        this.email = sc.nextLine().trim();
        if (!this.email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            throw new SchoolDataException("Invalid email format.");
        }
    }

    // Getters & setters
    public String getSchoolName() {
        return schoolName;
    }
    public void setSchoolName(String schoolName) {
        this.schoolName = schoolName;
    }
    public String getAddress() {
        return address;
    }
    public void setAddress(String address) {
        this.address = address;
    }
    public String getPhoneNumber() {
        return phoneNumber;
    }
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
}
