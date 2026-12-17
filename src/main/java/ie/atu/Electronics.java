package ie.atu;

public class Electronics extends Product{
    private int warrentyMonths;

    public Electronics(String name, double price, int warrentyMonths) {
        super(name, price);
        this.warrentyMonths = warrentyMonths;
    }

    public int getWarrentyMonths() {
        return warrentyMonths;
    }

    @Override
    public String toString() {
        return super.toString() + " | warrentyMonths=" + warrentyMonths;
    }
    @Override
    public double calculatePrice() {
        return getPrice() * 0.95;
    }
}
