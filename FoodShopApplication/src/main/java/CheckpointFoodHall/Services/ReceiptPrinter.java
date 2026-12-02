package CheckpointFoodHall.Services;

import CheckpointFoodHall.Models.Receipt;
import CheckpointFoodHall.Models.OrderItem;
import CheckpointFoodHall.Models.CustomizationOption;

import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;

public class ReceiptPrinter {

    public String formatReceipt(Receipt receipt) {

        StringBuilder builder = new StringBuilder();

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("MM/dd/yyyy hh:mm a");

        builder.append("\n========================================\n");
        builder.append("              CHECKPOINT\n");
        builder.append("    Refuel for your next adventure.\n");
        builder.append("========================================\n");

        builder.append(receipt.getRestaurantName().toUpperCase())
                .append("\n\n");

        builder.append("Transaction ID: ")
                .append(receipt.getReceiptId())
                .append("\n");

        builder.append("Date: ")
                .append(receipt.getTransactionDate().format(formatter))
                .append("\n");

        builder.append("----------------------------------------\n");
        builder.append("YOUR LOADOUT\n");
        builder.append("----------------------------------------\n");

        for (OrderItem item : receipt.getItems()) {

            builder.append(item.getQuantity())
                    .append(" x ")
                    .append(item.getMenuItem().getName())
                    .append("\n");

            for (Map.Entry<String, List<CustomizationOption>> entry
                    : item.getSelectedCustomizations().entrySet()) {

                builder.append("   ")
                        .append(entry.getKey())
                        .append(":\n");

                for (CustomizationOption option : entry.getValue()) {

                    builder.append("     - ")
                            .append(option.getName());

                    if (option.getPriceAdjustment().signum() > 0) {
                        builder.append(" (+$")
                                .append(option.getPriceAdjustment())
                                .append(" each)");
                    }

                    builder.append("\n");
                }
            }

            builder.append("   Unit Price: $")
                    .append(item.getUnitPrice())
                    .append("\n");

            builder.append("   Subtotal:   $")
                    .append(item.getSubtotal())
                    .append("\n\n");
        }

        builder.append("----------------------------------------\n");

        builder.append("ORDER TOTAL: $")
                .append(receipt.getTotal())
                .append("\n");

        builder.append("========================================\n");
        builder.append("         TRANSACTION COMPLETE\n");
        builder.append("    Thank you for visiting Checkpoint!\n");
        builder.append("========================================\n");

        return builder.toString();
    }

    public void printReceipt(Receipt receipt) {

        System.out.println(formatReceipt(receipt));
    }
}