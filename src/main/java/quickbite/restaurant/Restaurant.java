package quickbite.restaurant;

import java.math.BigDecimal;
import java.util.ArrayList;

import quickbite.orders.Order;
import quickbite.restaurant.menu.Menu;

public class Restaurant {
    private String name;
    private boolean isOpen;
    private final int restaurantID;
    private String description;
    private Menu menu;
    private ArrayList<Order> orderHistory;
    private BigDecimal taxRate;
    private RestaurantFileHandler rfh;
    private RestaurantIDManager ridm;

    public Restaurant(String name, String description, BigDecimal taxRate, int restaurantID, boolean isOpen, RestaurantFileHandler rfh, RestaurantIDManager ridm) {
        this.name = name;
        this.description = description;
        this.taxRate = taxRate;
        this.isOpen = isOpen;
        this.restaurantID = restaurantID;
        this.ridm = ridm;

        this.menu = new Menu(restaurantID);
        this.rfh = rfh;
    }

    public String getName() {return name;}
    public boolean getisOpen() {return isOpen;}
    public Menu getMenu() {return menu;}
    public String getDescription() {return description;}
    public BigDecimal getTaxRate() {return taxRate;}
    public int getRestaurantID() {return restaurantID;}

    public void setName(String name) {this.name = name;}
    public void setDescription(String description) {this.description = description;}
    public void setTaxRate(BigDecimal taxRate) {this.taxRate = taxRate;}
    public void openRestaurant() {isOpen = true;}
    public void closeRestaurant() {isOpen = false;}

    public void saveRestaurant() {
        rfh.saveRestaurant(this);
        menu.saveMenu(); //might remove this
        ridm.editName(restaurantID, name);
        ridm.saveFile();    
    }
    
}
