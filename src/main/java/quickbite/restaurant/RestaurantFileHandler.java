package quickbite.restaurant;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;

public class RestaurantFileHandler {
    String file = "Restaurants/";
    Path filePath;
    int restaurantID;
    RestaurantIDManager ridm;

    RestaurantFileHandler(RestaurantIDManager ridm) {
        this.ridm = ridm;
    }

    public Restaurant getRestaurant(String name) {
        Restaurant restaurant = null;
        restaurantID = ridm.getID(name);
        if (restaurantID == -1) {
            return restaurant;
        }
        else {
            file = "Restaurants/" + restaurantID + "/restaurant.txt";
            filePath = Path.of(file);
            if (Files.exists(filePath)) {
                try (BufferedReader br = new BufferedReader(new FileReader(file))) {
                    String line;
                    while((line = br.readLine()) != null) {
                        String[] parts = line.split("\0");
                        String restaurantName = parts[0];
                        String description = parts[1];
                        BigDecimal taxRate = BigDecimal.valueOf(Double.parseDouble(parts[2]));
                        boolean isOpen = Boolean.parseBoolean(parts[3]);
                        restaurant = new Restaurant(restaurantName, description, taxRate, restaurantID, isOpen, this, ridm);
                    }
                } 
                catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
        return restaurant;
    }

    public void saveRestaurant(Restaurant restaurant) {
        file = "Restaurants/" + restaurant.getRestaurantID() + "/restaurant.txt";
        StringBuilder sb = new StringBuilder();
        sb.append(restaurant.getName()).append("\0")
        .append(restaurant.getDescription()).append("\0")
        .append(restaurant.getTaxRate().toString()).append("\0")
        .append(restaurant.getisOpen()).append("\n");
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {
            bw.write(sb.toString());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
