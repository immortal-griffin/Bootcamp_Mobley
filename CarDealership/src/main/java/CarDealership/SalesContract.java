package CarDealership;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class SalesContract extends Contract{
    private BigDecimal salesTaxAmount;
    private BigDecimal recordingFee;
    private BigDecimal processingFee;
    private boolean finance;

    public SalesContract(String date, String customerName, String customerEmail, Vehicle vehicleSold, boolean finance) {
        super(date, customerName, customerEmail, vehicleSold);
        this.finance = finance;

        BigDecimal price = vehicleSold.getPrice();
        this.salesTaxAmount = price.multiply(new BigDecimal("0.05")).setScale(2, RoundingMode.HALF_UP);
        this.recordingFee = new BigDecimal("100.00");

        if (price.compareTo(new BigDecimal("10000.00")) < 0) {
            this.processingFee = new BigDecimal("295.00");
        } else {
            this.processingFee = new BigDecimal("495.00");
        }
    }

    public BigDecimal getSalesTaxAmount() {
        return salesTaxAmount;
    }

    public void setSalesTaxAmount(BigDecimal salesTaxAmount) {
        this.salesTaxAmount = salesTaxAmount;
    }

    public BigDecimal getRecordingFee() {
        return recordingFee;
    }

    public void setRecordingFee(BigDecimal recordingFee) {
        this.recordingFee = recordingFee;
    }

    public BigDecimal getProcessingFee() {
        return processingFee;
    }

    public void setProcessingFee(BigDecimal processingFee) {
        this.processingFee = processingFee;
    }

    public boolean isFinance() {
        return finance;
    }

    public void setFinance(boolean finance) {
        this.finance = finance;
    }

    @Override
    public BigDecimal getTotalPrice() {
        return getVehicleSold().getPrice()
                .add(salesTaxAmount)
                .add(recordingFee)
                .add(processingFee)
                .setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public BigDecimal getMonthlyPayment() {
        if (!finance) {
            return BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
        }

        BigDecimal vehiclePrice = getVehicleSold().getPrice();
        double annualRate;
        int months;

        if (vehiclePrice.compareTo(new BigDecimal("10000.00")) >= 0) {
            annualRate = 0.0425;
            months = 48;
        } else {
            annualRate = 0.0525;
            months = 24;
        }

        double principal = getTotalPrice().doubleValue();
        double monthlyRate = annualRate / 12.0;
        double payment = principal * (monthlyRate * Math.pow(1 + monthlyRate, months))
                / (Math.pow(1 + monthlyRate, months) - 1);

        return BigDecimal.valueOf(payment).setScale(2, RoundingMode.HALF_UP);
    }
}

