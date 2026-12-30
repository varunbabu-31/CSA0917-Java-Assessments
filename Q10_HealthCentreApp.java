import java.util.*;

interface FeePolicy {
    double apply(double baseFee);
}

class StandardFeePolicy implements FeePolicy {
    @Override public double apply(double baseFee) { return baseFee; }
}

class SubsidisedFeePolicy implements FeePolicy {
    private final double discountRate;
    SubsidisedFeePolicy(double discountRate) {
        if (discountRate < 0 || discountRate > 1) throw new IllegalArgumentException("Invalid discount");
        this.discountRate = discountRate;
    }
    @Override public double apply(double baseFee) {
        return Math.round(baseFee * (1.0 - discountRate) * 100.0) / 100.0;
    }
}

public class Q10_HealthCentreApp {
    public static void main(String[] args) {
        FeePolicy std = new StandardFeePolicy();
        FeePolicy sub = new SubsidisedFeePolicy(0.50);
        System.out.println("Standard Fee (400): Rs." + std.apply(400.0));
        System.out.println("Tele-Consult + 50% Subsidy (500*0.80): Rs." + sub.apply(500.0 * 0.80));
    }
}
