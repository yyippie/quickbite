package quickbite.restaurant;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;

public class RestaurantIDManager {
    int idCounter = 0;
    HashMap<Integer, String> idMap = new HashMap<>();
    File file = new File("Restaurants/restaurantIDs.txt");
    Path filePath = file.toPath();

    public RestaurantIDManager() {
        idMap = readFile();
    }

    private HashMap<Integer, String> readFile() {
        idMap = new HashMap<>();
        if (Files.exists(filePath)) {
            try (BufferedReader br = new BufferedReader(new FileReader(file))) {
                String line;
                while((line = br.readLine()) != null) {
                    String[] parts = line.split("\0");
                    int id = Integer.parseInt(parts[0]);
                    String name = parts[1];
                    if (id >= idCounter) {
                        idCounter = id + 1;
                    }
                    idMap.put(id, name);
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
        return idMap;
    }

    public void saveFile(){
        StringBuilder sb = new StringBuilder();
        for (Integer id : idMap.keySet()) {
            sb.append(id).append("\0").append(idMap.get(id)).append("\n");
         }
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {
            bw.write(sb.toString());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void addRestaurant(String name, int id) {
        idMap.put(id, name);
    }

    public int getID(String name) {
        for (Integer id : idMap.keySet()) {
            if (idMap.get(id).equals(name)) {
                return id;
            }
        }
        return -1;
    }

    public String getName(int id) {
        return idMap.getOrDefault(id, null);
    }

    public void editName(int id, String newName) {
        idMap.put(id, newName);
    }

    public int getNextID() {
        return idCounter++;
    }


}
