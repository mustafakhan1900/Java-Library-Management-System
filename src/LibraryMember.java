import java.util.ArrayList;
import java.util.Scanner;
public class LibraryMember {
    private String name;
    private int age;
    private String type;
    private String contactNumber;

    public LibraryMember(String name, int age, String type, String contactNumber) {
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


class LibraryClient1{
    private ArrayList<LibraryMember> memberList = new ArrayList<>();

    public void addMember() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Member Type (Student/Working Person): ");
        String type = sc.nextLine();
        System.out.print("Enter Member Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Member Age: ");
        int age = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Member Contact Number: ");
        String contactNumber = sc.nextLine();
        LibraryMember member = new LibraryMember(name, age, type, contactNumber);
        memberList.add(member);
    }

    public void deleteMember() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the name of the member to delete: ");
        String name = sc.nextLine();
        boolean deleted = false;
        for (LibraryMember member : memberList) {
            if (member.getName().equalsIgnoreCase(name)) {
                memberList.remove(member);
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
        int studentCount = 0;
        int workingPersonCount = 0;
        for (LibraryMember member : memberList) {
            if (member.getType().equalsIgnoreCase("student")) {
                studentCount++;
            } else if (member.getType().equalsIgnoreCase("working person")) {
                workingPersonCount++;
            }
            System.out.println(member.toString());
        }
        System.out.println("Total number of members in the library: " + memberList.size());
        System.out.println("Number of students: " + studentCount);
        System.out.println("Number of working persons: " + workingPersonCount);
    }

    public static void main(String[] args) {
        LibraryClient1 zz = new LibraryClient1();
        Scanner sc = new Scanner(System.in);
        boolean isRunning = true;
        while (isRunning) {
            System.out.println("1. Add Member");
            System.out.println("2. Delete Member");
            System.out.println("3. Member Details");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    zz.addMember();
                    break;
                case 2:
                    zz.deleteMember();
                    break;
                case 3:
                    zz.detail();
                    break;
                case 4:
                    isRunning = false;
                    break;
                default:
                    System.out.println("Invalid choice, please try again.");
                    break;
            }
        }
    }
}





