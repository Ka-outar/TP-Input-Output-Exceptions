import java.util.Scanner;

public class Application {
    public static void main(String[] args) {
        ProductServiceImpl service = new ProductServiceImpl();
        Scanner scanner = new Scanner(System.in);

        service.getAll();

        while (true) {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Display product list");
            System.out.println("2. Search product by ID");
            System.out.println("3. Add new product");
            System.out.println("4. Delete product by ID");
            System.out.println("5. Save products");
            System.out.println("6. Exit");
            System.out.print("Choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    for (Product p : service.getAll()) System.out.println(p);
                    break;
                case 2:
                    System.out.print("Enter ID: ");
                    Product p = service.findById(scanner.nextLong());
                    System.out.println(p != null ? p : "No product found.");
                    break;
                case 3:
                    System.out.print("ID: "); long id = scanner.nextLong(); scanner.nextLine();
                    System.out.print("Name: "); String name = scanner.nextLine();
                    System.out.print("Brand: "); String brand = scanner.nextLine();
                    System.out.print("Price: "); double price = scanner.nextDouble(); scanner.nextLine();
                    System.out.print("Description: "); String desc = scanner.nextLine();
                    System.out.print("Stock: "); int stock = scanner.nextInt();
                    service.add(new Product(id, name, brand, price, desc, stock));
                    break;
                case 4:
                    System.out.print("Enter ID to delete: ");
                    service.delete(scanner.nextLong());
                    break;
                case 5:
                    service.saveAll();
                    break;
                case 6:
                    System.out.println("Goodbye!");
                    scanner.close();
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}