import java.util.*;

public class EmployeeManagement {

    static Map<Integer, Employees> employees = new HashMap<>();
    static Scanner sc = new Scanner(System.in);
    public static void addEmployee() {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (employees.containsKey(id)) {
            System.out.println("Employee already exists");
            return;
        }

        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("Department: ");
        String dept = sc.nextLine();

        System.out.print("Salary: ");
        double salary = sc.nextDouble();

        employees.put(
            id,
            new Employees(
                id,
                name,
                dept,
                salary
            )
        );

        System.out.println("Employee Added");
    }

    public static void display() {

        if (employees.isEmpty()) {
            System.out.println("No records");
            return;
        }

        for (Employees e : employees.values()) {
            System.out.println(e);
        }
    }

    public static void update() {

        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (employees.containsKey(id)) {

            System.out.print("New Name: ");
            String name =
                    sc.nextLine();

            employees
                .get(id)
                .setName(name);

            System.out.println("Updated");
        }
        else {
            System.out.println("Not Found");
        }
    }

    public static void delete() {

        System.out.println("Enter ID: ");

        int id = sc.nextInt();

        employees.remove(id);

        System.out.println("Deleted");
    }

    public static void main(String[] args) {

        while (true) {

            System.out.println("\n1.Add");
            System.out.println("2.View");
            System.out.println("3.Update");
            System.out.println("4.Delete");

            System.out.println("5.Exit");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    addEmployee();
                    break;

                case 2:
                    display();
                    break;

                case 3:
                    update();
                    break;

                case 4:
                    delete();
                    break;

                case 5:
                    System.exit(0);
            }
        }
    }
}