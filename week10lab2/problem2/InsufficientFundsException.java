package problem2;

public class InsufficientFundsException extends Exception {
    private double shortfall;

    public InsufficientFundsException(double shortfall) {
        this.shortfall = shortfall;
    }

    @Override
    public String getMessage() {
        return "Insufficient funds. You are short by $" + String.format("%.2f", shortfall);
    }
}