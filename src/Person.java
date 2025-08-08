import java.util.ArrayList;
import java.util.List;

public class Person {
    private String name;
    private String document;
    private String phone;
    private List<Address> addresses = new ArrayList<>();
    private List<BankAccount> accounts = new ArrayList<>();
    private List<Purchase> purchases = new ArrayList<>();

    public Person(String name, String document, String phone) {
        this.name = name;
        this.document = document;
        this.phone = phone;
    }

    public String getName() { return name; }
    public String getDocument() { return document; }
    public String getPhone() { return phone; }
    public List<Address> getAddresses() { return addresses; }
    public List<BankAccount> getAccounts() { return accounts; }
    public List<Purchase> getPurchases() { return purchases; }

    public void addAddress(Address address) {
        addresses.add(address);
    }

    public void addAccount(BankAccount account) {
        accounts.add(account);
    }

    public void addPurchase(Purchase purchase) {
        purchases.add(purchase);
    }

    @Override
    public String toString() {
        return name + " (" + document + ")";
    }
}
