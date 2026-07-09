import java.util.ArrayList;
import java.util.Scanner;

class MenuItem {
    String name;
    double price;

    MenuItem(String name, double price) {
        this.name = name;
        this.price = price;
    }
}

class OrderItem {
    String name;
    double price;
    int quantity;

    OrderItem(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    double getTotal() {
        return price * quantity;
    }
}

public class RestaurantBillingSystem {

    static ArrayList<MenuItem> menu = new ArrayList<>();
    static ArrayList<OrderItem> orders = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void addMenuItem() {
        System.out.print("Enter Item Name: ");
        String name = sc.next();

        System.out.print("Enter Item Price: ");
        double price = sc.nextDouble();

        menu.add(new MenuItem(name, price));
        System.out.println("Item Added Successfully!");
    }

    public static void removeMenuItem() {
        System.out.print("Enter Item Name to Remove: ");
        String name = sc.next();

        boolean found = false;

        for (int i = 0; i < menu.size(); i++) {
            if (menu.get(i).name.equalsIgnoreCase(name)) {
                menu.remove(i);
                found = true;
                System.out.println("Item Removed Successfully!");
                break;
            }
        }

        if (!found) {
            System.out.println("Item Not Found!");
        }
    }

    public static void displayMenu() {
        System.out.println("\n----- MENU -----");

        if (menu.size() == 0) {
            System.out.println("Menu is Empty.");
            return;
        }

        for (int i = 0; i < menu.size(); i++) {
            System.out.println((i + 1) + ". " + menu.get(i).name +
                    " - Rs." + menu.get(i).price);
        }
    }

    public static void placeOrder() {

        if (menu.size() == 0) {
            System.out.println("Menu is Empty!");
            return;
        }

        displayMenu();

        System.out.print("Enter Item Number: ");
        int choice = sc.nextInt();

        if (choice < 1 || choice > menu.size()) {
            System.out.println("Invalid Choice!");
            return;
        }

        System.out.print("Enter Quantity: ");
        int qty = sc.nextInt();

        MenuItem item = menu.get(choice - 1);

        orders.add(new OrderItem(item.name, item.price, qty));

        System.out.println("Order Added!");
    }

    public static void printBill() {

        if (orders.size() == 0) {
            System.out.println("No Orders!");
            return;
        }

        double subtotal = 0;

        System.out.println("\n========== RESTAURANT BILL ==========");
        System.out.printf("%-15s %-10s %-10s %-10s\n",
                "Item", "Price", "Qty", "Total");

        for (OrderItem o : orders) {

            System.out.printf("%-15s %-10.2f %-10d %-10.2f\n",
                    o.name, o.price, o.quantity, o.getTotal());

            subtotal += o.getTotal();
        }

        double gst = subtotal * 0.05;
        double total = subtotal + gst;

        System.out.println("---------------------------------------");
        System.out.printf("Subtotal : Rs. %.2f\n", subtotal);
        System.out.printf("GST (5%%): Rs. %.2f\n", gst);
        System.out.printf("Total    : Rs. %.2f\n", total);
        System.out.println("======================================");
    }

    public static void main(String[] args) {

        // Default Menu
        menu.add(new MenuItem("Burger", 120));
        menu.add(new MenuItem("Pizza", 250));
        menu.add(new MenuItem("Pasta", 180));
        menu.add(new MenuItem("Coffee", 80));

        int choice;

        do {
            System.out.println("\n====== RESTAURANT BILLING SYSTEM ======");
            System.out.println("1. Display Menu");
            System.out.println("2. Add Menu Item");
            System.out.println("3. Remove Menu Item");
            System.out.println("4. Place Order");
            System.out.println("5. Print Bill");
            System.out.println("6. Exit");

            System.out.print("Enter Choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    displayMenu();
                    break;

                case 2:
                    addMenuItem();
                    break;

                case 3:
                    removeMenuItem();
                    break;

                case 4:
                    placeOrder();
                    break;

                case 5:
                    printBill();
                    break;

                case 6:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 6);
    }
}