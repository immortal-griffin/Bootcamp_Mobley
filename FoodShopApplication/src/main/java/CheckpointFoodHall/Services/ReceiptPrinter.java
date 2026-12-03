package CheckpointFoodHall.Services;

import CheckpointFoodHall.Models.Receipt;
import CheckpointFoodHall.Models.OrderItem;
import CheckpointFoodHall.Models.CustomizationOption;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;
import java.util.Locale;

public class ReceiptPrinter {

    private static final String DIVIDER =
            "----------------------------------------\n";

    private static final String BORDER =
            "========================================\n";

    public String formatReceipt(Receipt receipt) {

        StringBuilder builder = new StringBuilder();

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("MM/dd/yyyy hh:mm a");

        builder.append("\n").append(BORDER);
        builder.append("              CHECKPOINT\n");
        builder.append("    Refuel for your next adventure.\n");
        builder.append(BORDER);

        builder.append(receipt.getRestaurantName()
                        .toUpperCase(Locale.ROOT))
                .append("\n\n");

        builder.append("Transaction ID: ")
                .append(receipt.getReceiptId())
                .append("\n");

        builder.append("Date: ")
                .append(receipt.getTransactionDate().format(formatter))
                .append("\n");

        builder.append("Restaurants: ")
                .append(receipt.getRestaurantCount())
                .append("\n");

        builder.append("Total Items: ")
                .append(receipt.getTotalQuantity())
                .append("\n");

        builder.append(DIVIDER);
        builder.append("YOUR LOADOUT\n");
        builder.append(DIVIDER);

        Map<String, List<OrderItem>> groupedItems =
                receipt.getItemsByRestaurant();

        for (Map.Entry<String, List<OrderItem>> entry
                : groupedItems.entrySet()) {

            String restaurantId = entry.getKey();

            List<OrderItem> restaurantItems =
                    entry.getValue();

            String restaurantName =
                    restaurantItems.get(0).getRestaurantName();

            builder.append("\n")
                    .append(restaurantName.toUpperCase(Locale.ROOT))
                    .append("\n");

            builder.append(DIVIDER);

            for (OrderItem item : restaurantItems) {

                appendOrderItem(builder, item);
            }

            builder.append("Restaurant Subtotal: ")
                    .append(formatPrice(
                            receipt.getRestaurantSubtotal(restaurantId)
                    ))
                    .append("\n");

            builder.append(DIVIDER);
        }

        builder.append("\nORDER SUMMARY\n");
        builder.append(DIVIDER);

        for (Map.Entry<String, List<OrderItem>> entry
                : groupedItems.entrySet()) {

            String restaurantName =
                    entry.getValue().get(0).getRestaurantName();

            builder.append(restaurantName)
                    .append(": ")
                    .append(formatPrice(
                            receipt.getRestaurantSubtotal(entry.getKey())
                    ))
                    .append("\n");
        }

        builder.append(DIVIDER);

        builder.append("ORDER TOTAL: ")
                .append(formatPrice(receipt.getTotal()))
                .append("\n");

        builder.append(BORDER);
        builder.append("         TRANSACTION COMPLETE\n");
        builder.append("    Thank you for visiting Checkpoint!\n");
        builder.append(BORDER);

        return builder.toString();
    }

    private void appendOrderItem(
            StringBuilder builder,
            OrderItem item) {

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

                BigDecimal adjustment =
                        option.getPriceAdjustment();

                if (adjustment != null
                        && adjustment.signum() != 0) {

                    builder.append(" (")
                            .append(adjustment.signum() > 0
                                    ? "+" : "-")
                            .append(formatPrice(adjustment.abs()))
                            .append(" each)");
                }

                builder.append("\n");
            }
        }

        builder.append("   Unit Price: ")
                .append(formatPrice(item.getUnitPrice()))
                .append("\n");

        builder.append("   Subtotal:   ")
                .append(formatPrice(item.getSubtotal()))
                .append("\n\n");
    }

    private String formatPrice(BigDecimal price) {

        return "$" + price.setScale(
                2,
                RoundingMode.HALF_UP
        ).toPlainString();
    }

    public void printReceipt(Receipt receipt) {

        System.out.println(formatReceipt(receipt));
    }
}