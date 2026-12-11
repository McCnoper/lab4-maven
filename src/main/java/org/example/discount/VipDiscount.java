package org.example.discount;

public class VipDiscount extends BaseDiscount {
    private final double percent;

    public VipDiscount(double percent) {
        super("VIP-знижка " + percent + "%");
        this.percent = percent;
    }

    @Override
    protected double computeRawDiscount(double orderAmount) {
        return orderAmount * (percent / 100.0);
    }
}