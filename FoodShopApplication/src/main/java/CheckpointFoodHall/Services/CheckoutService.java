package CheckpointFoodHall.Services;

import CheckpointFoodHall.Models.Order;
import CheckpointFoodHall.Models.Receipt;

public class CheckoutService {

    public boolean canCheckout(Order order) {

        return order != null && !order.isEmpty();
    }

    public Receipt completeOrder(String restaurantName, Order order) {

        if (!canCheckout(order)) {

            throw new IllegalStateException(
                    "Cannot checkout an empty order."
            );
        }

        Receipt receipt = new Receipt(restaurantName, order);

        order.clear();

        return receipt;
    }
}
