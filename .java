import java.util.Scanner;

public class BillingSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Inventory data
        String[] items = {"Pen", "Book", "Pencil", "Eraser", "Marker"};
        int[] prices = {10, 50, 5, 3, 20};
        int[] stock = {50, 20, 100, 30, 25};

        // Bills for 5 customers
        String[] bills = new String[5];
        for (int i = 0; i < 5; i++) {
            bills[i] = "";
        }

        while (true) {
            System.out.println("\n1. View Inventory");
            System.out.println("2. Make Purchase");
            System.out.println("3. View Bill");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            if (choice == 1) {
                // Show inventory
                for (int i = 0; i < items.length; i++) {
                    System.out.println((i+1) + ". " + items[i] + " - Rs." + prices[i] + " - Stock: " + stock[i]);
                }
            }
            else if (choice == 2) {
                // Purchase
                System.out.print("Enter customer number (1-5): ");
                int cust = sc.nextInt() - 1;
                System.out.print("Enter item number (1-" + items.length + "): ");
                int item = sc.nextInt() - 1;
                System.out.print("Enter quantity: ");
                int qty = sc.nextInt();

                if (cust >= 0 && cust < 5 && item >= 0 && item < items.length) {
                    if (qty > 0 && qty <= stock[item]) {
                        stock[item] -= qty;
                        int total = qty * prices[item];
                        bills[cust] += items[item] + " x" + qty + " = Rs." + total + "\n";
                        System.out.println("Purchase successful!");
                    } else {
                        System.out.println("Not enough stock!");
                    }
                } else {
                    System.out.println("Invalid customer or item number!");
                }
            }
            else if (choice == 3) {
                // View bill
                System.out.print("Enter customer number (1-5): ");
                int cust = sc.nextInt() - 1;
                if (cust >= 0 && cust < 5) {
                    if (bills[cust].isEmpty()) {
                        System.out.println("No purchases yet.");
                    } else {
                        System.out.println("--- Bill for Customer " + (cust+1) + " ---");
                        System.out.println(bills[cust]);
                    }
                } else {
                    System.out.println("Invalid customer number!");
                }
            }
            else if (choice == 4) {
                System.out.println("Exiting...");
                break;
            }
            else {
                System.out.println("Invalid choice!");
            }
        }

        sc.close();
    }
}
