package quickbite.orders;

import java.time.LocalDateTime;
import java.util.ArrayList;

import quickbite.restaurant.Restaurant;
import quickbite.restaurant.RestaurantCreator;
import quickbite.user.CardType;

public class OrderCreator {
    private OrderIDManager oidm;
    private OrderFileHandler ofh;
    private int restaurantID;


    public OrderCreator(int restaurantID) {
        this.restaurantID = restaurantID;
        this.oidm = new OrderIDManager(restaurantID);
        this.ofh = new OrderFileHandler(restaurantID, oidm);
    }

    public boolean doesOrderExist(int orderID) {
        return oidm.doesOrderExist(orderID);
    }

    public Order createOrder(int customerID, CardType cardType, String cardNumber, ArrayList<OrderItem> orderItems) {
        RestaurantCreator rc = new RestaurantCreator();
        Restaurant restaurant = rc.loadRestaurant(restaurantID);
        int orderID = oidm.getNextID();
        Order order = new Order(orderID, restaurantID, customerID, LocalDateTime.now(), OrderType.PENDING, restaurant.getTaxRate(), cardType, cardNumber, orderItems, oidm, ofh);
        ofh.saveOrder(order);
        return order;
    }

    public Order loadOrder(int orderID) {
        if (!doesOrderExist(orderID)) {
            throw new IllegalArgumentException("Order with ID " + orderID + " does not exist.");
        }
        return ofh.getOrder(orderID);
    }

    public ArrayList<Order> getAllOfOrderType(OrderType type) {
        return ofh.getAllOfOrderType(type);
    }


}
