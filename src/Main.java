import java.util.*;

public class Main {
    static List<Person> persons = new ArrayList<>();
    static List<Store> stores = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            System.out.println("\n--- ShopEasy Menu ---");
            System.out.println("1. Register person");
            System.out.println("2. Register store");
            System.out.println("3. Add product to store");
            System.out.println("4. Add bank account to person");
            System.out.println("5. Make a purchase");
            System.out.println("6. Show purchases of a person");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");
            int option = Integer.parseInt(sc.nextLine());

            switch(option) {
                case 1: registerPerson(); break;
                case 2: registerStore(); break;
                case 3: addProductToStore(); break;
                case 4: addAccountToPerson(); break;
                case 5: makePurchase(); break;
                case 6: showPurchases(); break;
                case 0: running = false; break;
                default: System.out.println("Invalid option.");
            }
        }
        System.out.println("Goodbye!");
    }

    static void registerPerson() {
        System.out.print("Name: ");
        String name = sc.nextLine();
        System.out.print("Document: ");
        String doc = sc.nextLine();
        System.out.print("Phone: ");
        String phone = sc.nextLine();
        Person p = new Person(name, doc, phone);
        System.out.print("How many addresses? ");
        int n = Integer.parseInt(sc.nextLine());
        for (int i = 0; i < n; i++) {
            System.out.print("Street: ");
            String street = sc.nextLine();
            System.out.print("City: ");
            String city = sc.nextLine();
            System.out.print("Country: ");
            String country = sc.nextLine();
            p.addAddress(new Address(street, city, country));
        }
        persons.add(p);
        System.out.println("Person registered!");
    }

    static void registerStore() {
        System.out.print("Store name: ");
        String name = sc.nextLine();
        System.out.print("Street: ");
        String street = sc.nextLine();
        System.out.print("City: ");
        String city = sc.nextLine();
        System.out.print("Country: ");
        String country = sc.nextLine();
        Store s = new Store(name, new Address(street, city, country));
        stores.add(s);
        System.out.println("Store registered!");
    }

    static void addProductToStore() {
        Store s = chooseStore();
        if (s == null) return;
        System.out.print("Product name: ");
        String pname = sc.nextLine();
        System.out.print("Description: ");
        String desc = sc.nextLine();
        System.out.print("Price: ");
        double price = Double.parseDouble(sc.nextLine());
        Product p = new Product(pname, desc, price, s);
        s.addProduct(p);
        System.out.println("Product added to store!");
    }

    static void addAccountToPerson() {
        Person p = choosePerson();
        if (p == null) return;
        System.out.print("Account number: ");
        String number = sc.nextLine();
        System.out.print("Type (savings/current): ");
        String type = sc.nextLine();
        System.out.print("Initial balance: ");
        double balance = Double.parseDouble(sc.nextLine());
        p.addAccount(new BankAccount(number, type, balance));
        System.out.println("Account added!");
    }

    static void makePurchase() {
        Person p = choosePerson();
        if (p == null) return;
        if (stores.isEmpty()) {
            System.out.println("No stores available.");
            return;
        }
        Purchase purchase = new Purchase();
        while (true) {
            Store s = chooseStore();
            if (s == null) break;
            List<Product> prods = s.getProducts();
            if (prods.isEmpty()) {
                System.out.println("No products in this store.");
                continue;
            }
            System.out.println("Products:");
            for (int i = 0; i < prods.size(); i++) {
                System.out.println((i+1) + ". " + prods.get(i));
            }
            System.out.print("Choose product (0 to finish): ");
            int idx = Integer.parseInt(sc.nextLine()) - 1;
            if (idx == -1) break;
            if (idx >= 0 && idx < prods.size()) {
                purchase.addProduct(prods.get(idx));
                System.out.println("Product added to purchase.");
            }
        }
        if (!purchase.getProducts().isEmpty()) {
            p.addPurchase(purchase);
            System.out.println("Purchase made!\n" + purchase);
        } else {
            System.out.println("No products selected. Purchase canceled.");
        }
    }

    static void showPurchases() {
        Person p = choosePerson();
        if (p == null) return;
        List<Purchase> ps = p.getPurchases();
        if (ps.isEmpty()) {
            System.out.println("No purchases.");
        } else {
            for (Purchase pur : ps) {
                System.out.println("---");
                System.out.println(pur);
            }
        }
    }

    // Utility methods to choose person or store
    static Person choosePerson() {
        if (persons.isEmpty()) {
            System.out.println("No persons registered.");
            return null;
        }
        for (int i = 0; i < persons.size(); i++) {
            System.out.println((i+1) + ". " + persons.get(i));
        }
        System.out.print("Choose person: ");
        int idx = Integer.parseInt(sc.nextLine()) - 1;
        if (idx >= 0 && idx < persons.size()) {
            return persons.get(idx);
        }
        System.out.println("Invalid.");
        return null;
    }

    static Store chooseStore() {
        if (stores.isEmpty()) {
            System.out.println("No stores registered.");
            return null;
        }
        for (int i = 0; i < stores.size(); i++) {
            System.out.println((i+1) + ". " + stores.get(i));
        }
        System.out.print("Choose store: ");
        int idx = Integer.parseInt(sc.nextLine()) - 1;
        if (idx >= 0 && idx < stores.size()) {
            return stores.get(idx);
        }
        System.out.println("Invalid.");
        return null;
    }
}
