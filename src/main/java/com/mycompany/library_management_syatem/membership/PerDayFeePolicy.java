package com.mycompany.library_management_syatem.membership;

public record PerDayFeePolicy(double ratePerDay, double maxFine) implements FeePolicy {
    @Override
    public double calculateFine(long overdueDays) {
        return Math.min(maxFine, overdueDays * ratePerDay);
    }
}
