package quickbite.restaurantControllers;

import quickbite.restaurant.Restaurant;

public class RestaurantMenuModel {
    Restaurant restaurant = null;

    RestaurantMenuModel(Restaurant restaurant) {
        this.restaurant = restaurant;
    }

    public void openRestaurant() {
        restaurant.openRestaurant();
    }

    public void closeRestaurant() {
        restaurant.closeRestaurant();
    }

    public void setName(String name) {
        restaurant.setName(name);
    }

    public void setDescription(String description) {
        restaurant.setDescription(description);
    }
    
    public void saveRestaurant() {
        restaurant.saveRestaurant();
    }

    
}
