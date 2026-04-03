package Problem6;

class DigitalProduct extends TaxableProduct {
    private String LoadUrl;


    public DigitalProduct(String name, double price, String downloadUrl) {
        super(name, price);
        this.LoadUrl = downloadUrl;
    }


    @Override
    public void print() {
        super.print();
        System.out.println("Download URL: " + LoadUrl);
    }
}