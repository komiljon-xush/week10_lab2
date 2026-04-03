package Problem6;

public class StoreDemo {
    public static void main(String[] args) {
        Printable[] items = {
                new Product("Notebook", 5.00),
                new TaxableProduct("Lamp", 25.00),
                new DigitalProduct("Java E-Book", 50.00, "http://store.com/java-book")
        };

        double totalTax = 0;

        for (Printable item : items) {
            item.print();
            if (item instanceof Taxable) {
                totalTax += ((Taxable) item).calculateTax();
            }

        }

        System.out.println("Total tax collected: $" + String.format("%.2f", totalTax));
    }
}