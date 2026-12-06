package com.sufra.pricing;

public class DeliveryFeeCalculatorTest {
    public static void main(String[] args) {
        feeIsZeroAtFreeDeliveryThreshold();
        feeIsZeroAboveFreeDeliveryThreshold();
    }

    static void feeIsZeroAtFreeDeliveryThreshold() {
        long fee = new DeliveryFeeCalculator().feeFor(30_000L, 3);
        if (fee != 0) {
            throw new AssertionError("Expected no delivery fee at EGP 300.00, but got " + fee);
        }
    }

    static void feeIsZeroAboveFreeDeliveryThreshold() {
        long fee = new DeliveryFeeCalculator().feeFor(30_001L, 3);
        if (fee != 0) {
            throw new AssertionError("Expected no delivery fee above EGP 300.00, but got " + fee);
        }
    }
}
