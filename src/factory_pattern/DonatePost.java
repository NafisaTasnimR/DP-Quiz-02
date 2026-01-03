package factory_pattern;

public class DonatePost implements TreePost{
    @Override
    public String getDetails() {
        return "Donate Tree Post";
    }

    @Override
    public double getPrice() {
        return 0;
    }
}
