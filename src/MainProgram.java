import java.util.Scanner;

public class MainProgram {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("********** Library Management System **********");
            System.out.println("Select an option:");
            System.out.println("1. Do You Want to Borrow a Book?");
            System.out.println("2. Items");
            System.out.println("3. LibraryStaff ");
            System.out.println("4. LibraryMembers");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline character

            switch (choice) {
                case 1:
                    Borrowing.main(args);
                    break;
                case 2:
                    ItemClient.main(args);
                    break;
                case 3:
                    LibraryClient.main(args);
                    break;
                case 4:
                    LibraryClient1.main(args);
                    break;
                case 0:
                    System.out.println("Exiting the program. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
                    break;
            }
        } while (choice != 0);

        scanner.close();
    }
}
