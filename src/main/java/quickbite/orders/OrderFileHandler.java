package quickbite.orders;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.ArrayList;

import quickbite.user.CardType;

import java.math.BigDecimal;

public class OrderFileHandler {
    String file = "Orders/";
    Path filePath;
    int restaurantID;
    OrderIDManager oidm;

    public OrderFileHandler(int restaurantID, OrderIDManager oidm) {
        this.oidm = oidm;
        this.restaurantID = restaurantID;
    }

    public Order getOrder(int orderID) {
        Order order = null;
        if (orderID == -1) {
            return order;
        }
        else {
            OrderType orderType = oidm.getOrderType(orderID);
            file = "Orders/" + restaurantID + "/" + orderType +  "/" + orderID + "/order.txt";
            filePath = Path.of(file);
            if (Files.exists(filePath)) {
                try (BufferedReader br = new BufferedReader(new FileReader(file))) {
                    String line;
                    if((line = br.readLine()) != null) { //First line contains the order details
                        String[] parts = line.split("\0");
                        int customerID = Integer.parseInt(parts[0]);
                        LocalDateTime orderDate = LocalDateTime.parse(parts[1]);
                        orderType = OrderType.valueOf(parts[2]);
                        BigDecimal taxRate = new BigDecimal(parts[3]);
                        CardType cardType = CardType.valueOf(parts[4]);
                        String cardNumber = parts[5];
                        int itemCount = 0;
                        ArrayList<OrderItem> orderItems = new ArrayList<OrderItem>();
                        if ((line = br.readLine()) != null) { //Second line contains number of order items
                            itemCount = Integer.parseInt(line); 
                            for (int i = 0; i < itemCount; i++) {
                                line = br.readLine();
                                if (line != null) {
                                    parts = line.split("\0");
                                    String name = parts[0];
                                    int quantity = Integer.parseInt(parts[1]);
                                    String modifications = parts[2];
                                    BigDecimal price = new BigDecimal(parts[3]);
                                    orderItems.add(new OrderItem(name, quantity, modifications, price));
                                    
                                }
                            }
                        }
                        order = new Order(orderID, restaurantID, customerID, orderDate, orderType, taxRate, cardType, cardNumber, orderItems, oidm, this);
                    }
                } 
                catch (Exception e) {
                    e.printStackTrace();
                }
            }
            else {
                try {
                    Files.createDirectories(filePath.getParent());
                    Files.createFile(filePath);
                } catch (Exception e) {
                    e.printStackTrace();
            }
            }
        }
        return order;
    }

    public void saveOrder(Order order) {
        deleteOrderFile(order.getOrderID());

        file = "Orders/" + restaurantID + "/" + order.getOrderType() +  "/" + order.getOrderID() + "/order.txt";
        StringBuilder sb = new StringBuilder();
        sb.append(order.getCustomerID()).append("\0")
            .append(order.getOrderDate()).append("\0")
            .append(order.getOrderType()).append("\0")
            .append(order.getTaxRate()).append("\0")
            .append(order.getCardType()).append("\0")
            .append(order.getCardNumber()).append("\n")
            .append(order.getOrderItems().size()).append("\n");
        for (OrderItem item : order.getOrderItems()) {
            sb.append(item.getName()).append("\0")
                .append(item.getQuantity()).append("\0")
                .append(item.getModifications()).append("\0")
                .append(item.getPrice()).append("\n");
        }
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {
            bw.write(sb.toString());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public ArrayList<Order> getAllOfOrderType(OrderType orderType) {
        ArrayList<Order> orders = new ArrayList<>();
        for (Integer id : oidm.getAllOfOrderTypes(orderType)) {
            orders.add(getOrder(id));
        }
        return orders;
    }

    private void deleteOrderFile(int orderID) {
        file = "Orders/" + restaurantID + "/" + oidm.getOrderType(orderID) +  "/" + orderID + "/order.txt";
        Path path = Path.of(file);
        try {
            Files.deleteIfExists(path);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}