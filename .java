import java.util.Scanner;

public class BasicInventory {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Inventory counts
        int apples = 0;
        int bananas = 0;
        int oranges = 0;

        int choice = 0;

        while (choice != 4) {
            System.out.println("\n=== Simple Inventory Menu ===");
            System.out.println("1. Add Items");
            System.out.println("2. Remove Items");
            System.out.println("3. View Inventory");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            if (choice == 1) {
                System.out.println("Add to which item? (1: Apples, 2: Bananas, 3: Oranges)");
                int item = sc.nextInt();
                System.out.print("Enter quantity: ");
                int qty = sc.nextInt();

                if (item == 1) {
                    apples += qty;
                    System.out.println(qty + " Apples added.");
                } else if (item == 2) {
                    bananas += qty;
                    System.out.println(qty + " Bananas added.");
                } else if (item == 3) {
                    oranges += qty;
                    System.out.println(qty + " Oranges added.");
                } else {
                    System.out.println("Invalid item.");
                }

            } else if (choice == 2) {
                System.out.println("Remove from which item? (1: Apples, 2: Bananas, 3: Oranges)");
                int item = sc.nextInt();
                System.out.print("Enter quantity: ");
                int qty = sc.nextInt();

                if (item == 1) {
                    if (apples >= qty) {
                        apples -= qty;
                        System.out.println(qty + " Apples removed.");
                    } else {
                        System.out.println("Not enough Apples in stock.");
                    }
                } else if (item == 2) {
                    if (bananas >= qty) {
                        bananas -= qty;
                        System.out.println(qty + " Bananas removed.");
                    } else {
                        System.out.println("Not enough Bananas in stock.");
                    }
                } else if (item == 3) {
                    if (oranges >= qty) {
                        oranges -= qty;
                        System.out.println(qty + " Oranges removed.");
                    } else {
                        System.out.println("Not enough Oranges in stock.");
                    }
                } else {
                    System.out.println("Invalid item.");
                }

            } else if (choice == 3) {
                System.out.println("\n--- Current Inventory ---");
                System.out.println("Apples: " + apples);
                System.out.println("Bananas: " + bananas);
                System.out.println("Oranges: " + oranges);

            } else if (choice == 4) {
                System.out.println("Exiting... Goodbye!");
            } else {
                System.out.println("Invalid choice, try again.");
            }
        }

        sc.close();
    }
}
