package quickbite.orders;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.ArrayList;

import quickbite.restaurant.RestaurantIDManager;
import quickbite.user.CardType;
import quickbite.user.UserIDManager;

public class Order {
    private final ArrayList<OrderItem> orderItems;
    private final int orderID;
    private final int restaurantID;
    private final String customerName;
    private final int customerID;
    private final String restaurantName;
    private final LocalDateTime orderDate;
    private final int itemCount;
    private final BigDecimal subTotal;
    private final BigDecimal taxRate;
    private final BigDecimal taxSubTotal;
    private final BigDecimal grandTotal;
    private OrderType orderType;
    private final CardType cardType;
    private final String cardNumber; 

    private OrderIDManager oidm;
    private OrderFileHandler ofh;

    public Order(int orderID, int restaurantID, int customerID, LocalDateTime orderDate, OrderType orderType, BigDecimal taxRate, CardType cardType, String cardNumber, ArrayList<OrderItem> orderItems, OrderIDManager oidm, OrderFileHandler ofh) {
        this.orderID = orderID;
        this.restaurantName = new RestaurantIDManager().getName(restaurantID);
        this.restaurantID = restaurantID;
        this.customerName = new UserIDManager().getUserName(customerID);
        this.customerID = customerID;
        this.orderDate = orderDate;
        this.orderType = orderType;
        this.taxRate = taxRate;
        this.cardType = cardType;
        this.cardNumber = cardNumber;
        this.orderItems = orderItems;
        itemCount = orderItems.size();
        BigDecimal tempSubTotal = BigDecimal.valueOf(-1);
        for (OrderItem item : orderItems) {
            tempSubTotal = item.getSubTotal().add(tempSubTotal);
        }
        this.subTotal = tempSubTotal.setScale(2, RoundingMode.UP);
        this.taxSubTotal = tempSubTotal.multiply(taxRate).setScale(2, RoundingMode.UP);
        this.grandTotal = tempSubTotal.add(this.taxSubTotal);
        this.oidm = oidm;
        this.ofh = ofh;
    }

    public int getOrderID() {return orderID;}
    public int getRestaurantID() {return restaurantID;}
    public String getRestaurantName() {return restaurantName;}
    public int getCustomerID() {return customerID;}
    public String getCustomerName() {return customerName;}
    public LocalDateTime getOrderDate() {return orderDate;}
    public OrderType getOrderType() {return orderType;}
    public BigDecimal getTaxRate() {return taxRate;}
    public CardType getCardType() {return cardType;}
    public String getCardNumber() {return cardNumber;}
    public ArrayList<OrderItem> getOrderItems() {return orderItems;}
    public int getItemCount() {return itemCount;}
    public BigDecimal getSubTotal() {return subTotal;}
    public BigDecimal getTaxSubTotal() {return taxSubTotal;}
    public BigDecimal getGrandTotal() {return grandTotal;}

    public void setOrderType(OrderType orderType) {this.orderType = orderType;}

    public ArrayList<String> getAllItemNames() {
        ArrayList<String> itemNames = new ArrayList<>();
        String tempName = "";
        for (OrderItem item : orderItems) {
            tempName = item.getName();
            if (item.getModifications() != "") {
                tempName += "\n (" + item.getModifications() + ")";
            }
            itemNames.add(tempName);
        }
        return itemNames;
    }

    public void saveOrder() {
        ofh.saveOrder(this);
        oidm.editOrderType(orderID, orderType);
        oidm.saveFile();
    }
}
