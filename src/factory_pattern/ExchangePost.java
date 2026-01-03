package factory_pattern;

public class ExchangePost implements TreePost{
    @Override
    public String getDetails() {
        return "Exchange Tree Post";
    }

    @Override
    public double getPrice() {
        return 0;
    }
}
