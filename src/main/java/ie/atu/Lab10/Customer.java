package ie.atu.Lab10;

public class Customer implements Printable {
    String name;
    String email;

    public Customer(String name, String email) {
        this.name = name;
        this.email = email;
    }

    @Override
    public String getDisplayText() {
        return "Customer: " + name + ", Email: " + email;
    }
}
