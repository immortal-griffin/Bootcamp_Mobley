package CheckpointFoodHall.Services;

import CheckpointFoodHall.Models.Order;
import CheckpointFoodHall.Models.Receipt;

public class CheckoutService {

    public boolean canCheckout(Order order) {

        return order != null && !order.isEmpty();
    }

    public Receipt completeOrder(Order order) {

        if (!canCheckout(order)) {

            throw new IllegalStateException(
                    "Cannot checkout an empty order."
            );
        }

        Receipt receipt = new Receipt(order);

        order.clear();

        return receipt;
    }
}
