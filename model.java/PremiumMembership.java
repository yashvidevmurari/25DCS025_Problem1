package club.model;

public class PremiumMembership extends Membership implements Freezable {

    private int frozenDays = 0;

    public PremiumMembership(String name, int months) {
        super(name, months);
    }

    public PremiumMembership(String name) {
        super(name);
    }

    @Override
    public String type() {
        return "PREMIUM";
    }

    @Override
    protected double monthlyFee() {
        return 2500;
    }

    @Override
    public double totalFee() {

        double total = super.totalFee();

        if (getMonths() >= 6) {
            total = total - (total * 0.10);
        }

        return total;
    }

    @Override
    public void freeze(int days) throws FreezeLimitException {

        int left = MAX_FREEZE_DAYS - frozenDays;

        if (days <= 0) {
            throw new IllegalArgumentException("Invalid freeze days");
        }

        if (days <= left) {
            frozenDays = frozenDays + days;
        } else {
            throw new FreezeLimitException(
                "Freeze limit exceeded: only " + left + " day(s) left"
            );
        }
    }

    @Override
    public int getFrozenDays() {
        return frozenDays;
    }
}