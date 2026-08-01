import java.util.HashMap;
import java.util.Scanner;

public class Item {
    private HashMap<String, Integer> items = new HashMap<>();

    public void addItem(String name, int quantity) {
        if (items.containsKey(name)) {
            int oldQuantity = items.get(name);
            items.put(name, oldQuantity + quantity);
        } else {
            items.put(name, quantity);
        }
        System.out.println("Item added successfully.");
    }

    public void editItem(String name, int quantity) {
        if (items.containsKey(name)) {
            items.put(name, quantity);
            System.out.println("Item updated successfully.");
        } else {
            System.out.println("Item not found.");
        }
    }

    public void deleteItem(String name) {
        if (items.containsKey(name)) {
            items.remove(name);
            System.out.println("Item deleted successfully.");
        } else {
            System.out.println("Item not found.");
        }
    }

    public void updateItem(String name, int deltaQuantity) {
        if (items.containsKey(name)) {
            int oldQuantity = items.get(name);
            items.put(name, oldQuantity + deltaQuantity);
            System.out.println("Item quantity updated successfully.");
        } else {
            System.out.println("Item not found.");
        }
    }

    public void detailItem(String name) {
        if (items.containsKey(name)) {
            int quantity = items.get(name);
            System.out.println("Item: " + name + ", Quantity: " + quantity);
        } else {
            System.out.println("Item not found.");
        }
    }

    public HashMap<String, Integer> getItems() {
        return items;
    }
}
class ItemClient {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Item item = new Item();

        while (true) {
            System.out.println("Select an operation:");
            System.out.println("1. Add item");
            System.out.println("2. Edit item");
            System.out.println("3. Delete item");
            System.out.println("4. Update item quantity");
            System.out.println("5. Detail item");
            System.out.println("6. Exit");

            int choice = scanner.nextInt();
            scanner.nextLine(); // consume the newline character

            switch (choice) {
                case 1:
                    System.out.print("Enter item name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter item quantity: ");
                    int quantity = scanner.nextInt();
                    scanner.nextLine(); // consume the newline character
                    item.addItem(name, quantity);
                    break;
                case 2:
                    System.out.print("Enter item name: ");
                    name = scanner.nextLine();
                    System.out.print("Enter new item quantity: ");
                    quantity = scanner.nextInt();
                    scanner.nextLine(); // consume the newline character
                    item.editItem(name, quantity);
                    break;
                case 3:
                    System.out.print("Enter item name: ");
                    name = scanner.nextLine();
                    item.deleteItem(name);
                    break;
                case 4:
                    System.out.print("Enter item name: ");
                    name = scanner.nextLine();
                    System.out.print("Enter quantity delta (+/-): ");
                    int deltaQuantity = scanner.nextInt();
                    scanner.nextLine(); // consume the newline character
                    item.updateItem(name, deltaQuantity);
                    break;
                case 5:
                    System.out.print("Enter item name: ");
                    name = scanner.nextLine();
                    item.detailItem(name);
                    break;
                case 6:
                    System.out.println("Exiting program...");
                    return;
                default:
                    System.out.println("Invalid choice.");
            }




            // Print the current state of the item inventory
            System.out.println("Current inventory:");
            for (String itemName : item.getItems().keySet()) {
                int itemQuantity = item.getItems().get(itemName);
                System.out.println(itemName + ": " + itemQuantity);
            }
        }
    }
}
