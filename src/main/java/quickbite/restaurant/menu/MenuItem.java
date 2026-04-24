package quickbite.restaurant.menu;

import java.math.BigDecimal;

public class MenuItem {
    private String name;
    private final int menuItemID;
    private final int restaurantID;
    private String description;
    private MenuType type;
    private BigDecimal price;
    private boolean isAvailable;

    public MenuItem(String name, int menuItemID, int restaurantID, String description, MenuType type, BigDecimal price, boolean isAvailable) {
        this.name = name;
        this.menuItemID = menuItemID;
        this.restaurantID = restaurantID;
        this.description = description;
        this.type = type;
        this.price = price;
        this.isAvailable = isAvailable;
    }

    public String getName() {return name;}
    public int getMenuItemID() {return menuItemID;}
    public int getRestaurantID() {return restaurantID;}
    public String getDescription() {return description;}
    public MenuType getType() {return type;}
    public BigDecimal getPrice() {return price;}
    public boolean isAvailable() {return isAvailable;}

    public void setName(String name) {this.name = name;}
    public void setDescription(String description) {this.description = description;}
    public void makeAvailable() {isAvailable = true;}
    public void makeUnavailable() {isAvailable = false;}

    public void changePrice(BigDecimal price) {
        if (price.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Price cannot be negative");
        }
        else {
            this.price = price;
        }
    }
}
