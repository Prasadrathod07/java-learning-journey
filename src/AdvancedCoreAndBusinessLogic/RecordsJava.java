// Record Notes
/*
- What is a Record?
  It is a special, readymade Java class used only to store and transfer data safely.

- Key Features:
  1. Immutable (Read-Only): Once data is added, it cannot be changed.
  2. No Setters: It does not have setName() or setPrice() methods.
  3. Data Insertion: Data can ONLY be added once while creating the object (using Constructor).
  4. Less Code (No Boilerplate): Java automatically creates:
     - private final variables
     - Constructor
     - Getters -> name(), price() (no 'get' word needed)
     - toString(), equals(), and hashCode()

- Where to use?
  - Sending and receiving API data (DTOs in GET/POST requests).
  - Storing fixed settings/configs that should never change.

- Where NOT to use?
  - Database tables (@Entity in JPA/Hibernate) because they need Setters to update data.
  - Cannot extend (inherit) any other class.

==> Old Way (Before Record - Too much code):
private static class Product {
    private final String name;
    private final int price;
    Product(String name, int price) {
        this.name = name;
        this.price = price;
    }
    // + getters, toString(), equals(), hashCode()
}

==> New Way (With Record - Just 1 line):
private record Product(String name, int price) {}


*/

record Product(String name, int price) {


    // Optional: Check data before saving (Compact Constructor)
    public Product {
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative");
        }
    }
}

public class RecordsJava {
    static void main(String[] args) {

        //Add data while creating the object (Constructor)
        Product p1 = new Product("Laptop", 50000);
        Product p2 = new Product("Laptop", 50000);

        System.out.println(p1.name());  //Laptop
        System.out.println(p1.price()); //50000

        System.out.println(p1);         // Product[name=Laptop, price=50000]

        System.out.println(p1.equals(p2)); // Output: true
    }
}
