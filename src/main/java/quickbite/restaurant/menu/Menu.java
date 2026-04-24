package quickbite.restaurant.menu;

import java.util.ArrayList;

public class Menu {
    ArrayList<MenuItem> menuItems;
    int restaurantID;
    MenuFileHandler mfh;

    public Menu(int restaurantID) {
        this.restaurantID = restaurantID;
        this.mfh = new MenuFileHandler(restaurantID);
        this.menuItems = mfh.getItems();
    }

    public void addMenuItem(MenuItem item) {
        menuItems.add(item);
    }

    public void removeMenuItem(MenuItem item) {
        menuItems.remove(item);
    }

    public void saveMenu() {
        mfh.saveItems(menuItems);
    }
}
