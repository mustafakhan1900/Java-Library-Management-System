import java.util.ArrayList;
import java.util.Scanner;

public class LibraryStaff {
    private String name;
    private int age;
    private String type;
    private String contactNumber;

    public LibraryStaff(String name, int age, String type, String contactNumber) {
        this.name = name;
        this.age = age;
        this.type = type;
        this.contactNumber = contactNumber;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getType() {
        return type;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    public String toString() {
        return "Name: " + name + "\nAge: " + age + "\nType: " + type + "\nContact Number: " + contactNumber + "\n";
    }
}

 class LibraryClient {
    private ArrayList<LibraryStaff> staffList = new ArrayList<>();

    public void addStaff() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Staff Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Staff Age: ");
        int age = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Staff Type: ");
        String type = sc.nextLine();
        System.out.print("Enter Staff Contact Number: ");
        String contactNumber = sc.nextLine();
        LibraryStaff staff = new LibraryStaff(name, age, type, contactNumber);
        staffList.add(staff);
    }

     public void deletestaff() {
         Scanner sc = new Scanner(System.in);
         System.out.print("Enter the name of the member to delete: ");
         String name = sc.nextLine();
         boolean deleted = false;
         for (LibraryStaff Staff : staffList) {
             if (Staff.getName().equalsIgnoreCase(name)) {
                 staffList.remove(Staff);
                 System.out.println("Member " + name + " has been deleted.");
                 deleted = true;
                 break;
             }
         }
         if (!deleted) {
             System.out.println("No member found with name " + name);
         }
     }
    public void detail() {
        System.out.println("Total number of staff in the library: " + staffList.size());
        for (LibraryStaff staff : staffList) {
            System.out.println(staff.toString());
        }
    }


    public static void main(String[] args) {
        LibraryClient client = new LibraryClient();
        Scanner sc = new Scanner(System.in);
        boolean isRunning = true;
        while (isRunning) {
            System.out.println("1. Add Staff");
            System.out.println("2. Delete Staff");
            System.out.println("3. Staff Details");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    client.addStaff();
                    break;
                case 2:
                    client.deletestaff();
                    break;
                case 3:
                    client.detail();
                    break;
                case 4:
                    isRunning = false;
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}

