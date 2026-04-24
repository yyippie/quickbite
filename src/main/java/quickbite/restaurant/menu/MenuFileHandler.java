package quickbite.restaurant.menu;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;

public class MenuFileHandler {
    String file;
    int restaurantID;
    Path filePath;
    

    public MenuFileHandler(int restaurantID) {
        this.restaurantID = restaurantID;
        file = "Restaurants/" + restaurantID + "/menu.txt";
        filePath = Paths.get(file);
    }

    public ArrayList<MenuItem> getItems(){
        ArrayList<MenuItem> items = new ArrayList<>();
        if (Files.exists(filePath)) {
            try (BufferedReader br = new BufferedReader(new FileReader(file))) {
                String line;
                while((line = br.readLine()) != null) {
                    String[] parts = line.split("\0");
                    String name = parts[0];
                    int menuItemID = Integer.parseInt(parts[1]);
                    int restaurantID = Integer.parseInt(parts[2]);
                    String description = parts[3];
                    MenuType type = MenuType.valueOf(parts[4]);
                    BigDecimal price = new BigDecimal(parts[5]);
                    boolean isAvailable = Boolean.parseBoolean(parts[6]);
                    MenuItem item = new MenuItem(name, menuItemID, restaurantID, description, type, price, isAvailable);
                    items.add(item);
                }
            } catch (Exception e) {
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
        return items;
    }

    public void saveItems(ArrayList<MenuItem> items) {
        StringBuilder sb = new StringBuilder();
        for (MenuItem item : items) {
            sb.append(item.getName()).append("\0")
                    .append(item.getMenuItemID()).append("\0")
                    .append(item.getRestaurantID()).append("\0")
                    .append(item.getDescription()).append("\0")
                    .append(item.getType().toString()).append("\0")
                    .append(item.getPrice().toString()).append("\0")
                    .append(item.isAvailable()).append("\n");
        }
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {
            bw.write(sb.toString());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
