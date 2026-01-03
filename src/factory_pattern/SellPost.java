package factory_pattern;

public class SellPost implements TreePost{
    @Override
    public String getDetails() {
        return "Sell Tree Post";
    }

    @Override
    public double getPrice() {
        return 500;
    }

}
