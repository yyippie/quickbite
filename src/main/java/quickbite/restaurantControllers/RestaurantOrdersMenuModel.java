package quickbite.restaurantControllers;

import java.util.ArrayList;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import quickbite.orders.Order;
import quickbite.orders.OrderCreator;
import quickbite.orders.OrderItem;
import quickbite.orders.OrderType;

public class RestaurantOrdersMenuModel {
    int restaurantID;
    ArrayList<Order> orders;
    OrderType orderType;
    OrderCreator oc;
    int currentOrderIndex = 0;
    Order currentOrder = orders.get(currentOrderIndex);

    RestaurantOrdersMenuModel(int restaurantID, OrderType orderType) {
        this.restaurantID = restaurantID;
        this.orderType = orderType;
        oc = new OrderCreator(restaurantID);
        orders = oc.getAllOfOrderType(orderType);
    }

    public Order getCurrentOrder() {
        if (orders.size() == 0) {
            return null;
        }
        currentOrder = orders.get(currentOrderIndex);
        return currentOrder;
    }

    public void setCurrentOrderType(OrderType newType) {
        currentOrder.setOrderType(newType);
    }

    public ObservableList<OrderItem> getObservableOrders() {
        return FXCollections.observableArrayList(currentOrder.getOrderItems());
    }

    public boolean hasNextOrder() {
        if (currentOrderIndex < orders.size() - 1) {
            currentOrderIndex++;
            return true;
        }
        return false;
    }

    public boolean hasPreviousOrder() {
        if (currentOrderIndex > 0) {
            currentOrderIndex--;
            return true;
        }
        return false;
    }

    public Order getNextOrder() {
        if (hasNextOrder()) {
            return orders.get(currentOrderIndex);
        }
        return null;
    }

    public Order getPreviousOrder() {
        if (hasPreviousOrder()) {
            return orders.get(currentOrderIndex);
        }
        return null;
    }

    public void saveCurrentOrder() {
        currentOrder.saveOrder();
    }

    public int getCurrentOrderIndex() {
        return currentOrderIndex; 
    }

    public int getTotalOrders() {
        return orders.size();
    }

}
