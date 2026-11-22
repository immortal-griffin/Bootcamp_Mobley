package CarDealership;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class LeaseContract extends Contract{
    private BigDecimal expectedEndingValue;
    private BigDecimal leaseFee;

    public LeaseContract(String date, String customerName, String customerEmail, Vehicle vehicleSold) {
        super(date, customerName, customerEmail, vehicleSold);

        BigDecimal price = vehicleSold.getPrice();
        this.expectedEndingValue = price.multiply(new BigDecimal("0.50")).setScale(2, RoundingMode.HALF_UP);
        this.leaseFee = price.multiply(new BigDecimal("0.07")).setScale(2, RoundingMode.HALF_UP);
    }

    public BigDecimal getExpectedEndingValue() {
        return expectedEndingValue;
    }

    public void setExpectedEndingValue(BigDecimal expectedEndingValue) {
        this.expectedEndingValue = expectedEndingValue;
    }

    public BigDecimal getLeaseFee() {
        return leaseFee;
    }

    public void setLeaseFee(BigDecimal leaseFee) {
        this.leaseFee = leaseFee;
    }

    @Override
    public BigDecimal getTotalPrice() {
        return expectedEndingValue.add(leaseFee).setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public BigDecimal getMonthlyPayment() {
        double principal = getTotalPrice().doubleValue();
        double monthlyRate = 0.04 / 12.0;
        int months = 36;

        double payment = principal * (monthlyRate * Math.pow(1 + monthlyRate, months))
                / (Math.pow(1 + monthlyRate, months) - 1);

        return BigDecimal.valueOf(payment).setScale(2, RoundingMode.HALF_UP);
    }
}
