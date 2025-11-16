import java.util.Scanner;

public class Entity {
    private int id;
    private String createdDate;
    private String updatedDate;

    public Entity(Scanner sc) throws SchoolDataException {
        System.out.print("Enter id (integer > 0): ");
        if (!sc.hasNextInt()) {
            throw new SchoolDataException("ID must be an integer.");
        }
        this.id = sc.nextInt();
        sc.nextLine(); // consume newline
        if (this.id <= 0)
            throw new SchoolDataException("ID must be > 0");

        System.out.print("Enter createdDate (not empty): ");
        this.createdDate = sc.nextLine().trim();
        if (this.createdDate.isEmpty())
            throw new SchoolDataException("createdDate cannot be empty");

        System.out.print("Enter updatedDate (not empty): ");
        this.updatedDate = sc.nextLine().trim();
        if (this.updatedDate.isEmpty())
            throw new SchoolDataException("updatedDate cannot be empty");
    }

    // Getters & setters
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getCreatedDate() {
        return createdDate;
    }
    public void setCreatedDate(String createdDate) {
        this.createdDate = createdDate;
    }
    public String getUpdatedDate() {
        return updatedDate;
    }
    public void setUpdatedDate(String updatedDate) {
        this.updatedDate = updatedDate;
    }
}
