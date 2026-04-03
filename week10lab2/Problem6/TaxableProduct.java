package Problem6;

class TaxableProduct extends Product implements Taxable {
    public TaxableProduct(String name, double price) {
        super(name, price);
    }

    @Override
    public double calculateTax() {
        return price * TAX_RATE;
    }

    @Override
    public void print() {
        double tax = calculateTax();
        System.out.println("Taxable Product: " + name + ", Base Price: $" + price +
                ", Tax: $" + String.format("%.2f", tax) + ", Total: $" + String.format("%.2f", (price + tax)));
    }
}