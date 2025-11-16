import java.util.Scanner;

public class Department extends School {
    private String departmentName;
    private String departmentCode;

    public Department(Scanner sc) throws SchoolDataException {
        super(sc);

        System.out.print("Enter departmentName: ");
        this.departmentName = sc.nextLine().trim();
        if (this.departmentName.isEmpty())
            throw new SchoolDataException("departmentName cannot be empty");

        System.out.print("Enter departmentCode (>=3 alphanumeric chars): ");
        this.departmentCode = sc.nextLine().trim();
        if (this.departmentCode.length() < 3 || !this.departmentCode.matches("[A-Za-z0-9]+")) {
            throw new SchoolDataException("departmentCode must be >=3 alphanumeric characters.");
        }
    }

    // Getters & setters
    public String getDepartmentName() {
        return departmentName;
        }
    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }
    public String getDepartmentCode() {
        return departmentCode;
    }
    public void setDepartmentCode(String departmentCode) {
        this.departmentCode = departmentCode;
    }
}
