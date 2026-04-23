package quickbite.restaurant;

import java.math.BigDecimal;

public class RestaurantCreator {
    RestaurantIDManager ridm = new RestaurantIDManager();
    RestaurantFileHandler rfh = new RestaurantFileHandler(ridm);

    public boolean doesRestaurantExist(String name) {
        return ridm.getID(name) != -1;
    }

    public Restaurant login(String name) {
        Restaurant restaurant = rfh.getRestaurant(name);
        return restaurant;
    }

    public Restaurant createRestaurant(String name, String description, double taxRate) {
        if (doesRestaurantExist(name)) {
            return null;
        }
        int tempID = ridm.getNextID();
        Restaurant restaurant = new Restaurant(name, description, BigDecimal.valueOf(taxRate), tempID, false, rfh, ridm);
        restaurant.saveRestaurant();
        ridm.addRestaurant(restaurant.getName(), restaurant.getRestaurantID());
        ridm.saveFile();
        return restaurant;
    }
}
