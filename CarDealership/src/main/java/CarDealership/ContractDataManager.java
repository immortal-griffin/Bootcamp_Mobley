package CarDealership;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class ContractDataManager {

    private static final String FILE_PATH = "contracts.csv";

    public static void saveContract(Contract contract) {
        Vehicle v = contract.getVehicleSold();

        String baseInfo = String.format("%s|%s|%s|%d|%d|%s|%s|%s|%s|%d|%.2f|%s",
                contract.getDate(),
                contract.getCustomerName(),
                contract.getCustomerEmail(),
                v.getVin(),
                v.getYear(),
                v.getMake(),
                v.getModel(),
                v.getVehicleType(),
                v.getColor(),
                v.getOdometer(),
                v.getPrice(),
                v.getStatus()
        );

        String fullRecord = "";

        if (contract instanceof SalesContract sale) {
            String financeOption = sale.isFinance() ? "YES" : "NO";
            fullRecord = String.format("SALE|%s|%.2f|%.2f|%.2f|%.2f|%s|%.2f",
                    baseInfo,
                    sale.getSalesTaxAmount(),
                    sale.getRecordingFee(),
                    sale.getProcessingFee(),
                    sale.getTotalPrice(),
                    financeOption,
                    sale.getMonthlyPayment()
            );
        } else if (contract instanceof LeaseContract lease) {
            fullRecord = String.format("LEASE|%s|%.2f|%.2f|%.2f|%.2f",
                    baseInfo,
                    lease.getExpectedEndingValue(),
                    lease.getLeaseFee(),
                    lease.getTotalPrice(),
                    lease.getMonthlyPayment()
            );
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH, true))) {
            writer.write(fullRecord);
            writer.newLine();
        } catch (IOException e) {
            System.out.println("Error saving contract: " + e.getMessage());
        }
    }
}