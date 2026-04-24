package quickbite.orders;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;

public class OrderIDManager {
    int idCounter = 0;
    HashMap<Integer, OrderType> idMap = new HashMap<>();
    File file = new File("Restaurants/restaurantIDs.txt");
    Path filePath = file.toPath();
    int restaurantID;

    public OrderIDManager(int restaurantID) {
        this.restaurantID = restaurantID;
        new File("Orders/" + restaurantID + "/OrderIDs.txt");
        idMap = readFile();
    }

    private HashMap<Integer, OrderType> readFile() {
        idMap = new HashMap<>();
        if (Files.exists(filePath)) {
            try (BufferedReader br = new BufferedReader(new FileReader(file))) {
                String line;
                while((line = br.readLine()) != null) {
                    String[] parts = line.split("\0");
                    int id = Integer.parseInt(parts[0]);
                    OrderType orderType = OrderType.fromString(parts[1]);
                    if (id >= idCounter) {
                        idCounter = id + 1;
                    }
                    idMap.put(id, orderType);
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
            sb.append(id).append("\0")
                .append(idMap.get(id)).append("\n");
         }
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {
            bw.write(sb.toString());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void addOrder(OrderType orderType, int id) {
        idMap.put(id, orderType);
    }

    public int getID(OrderType orderType) {
        for (Integer id : idMap.keySet()) {
            if (idMap.get(id).equals(orderType)) {
                return id;
            }
        }
        return -1;
    }

    public ArrayList<Integer> getAllOfOrderTypes(OrderType orderType) {
        ArrayList<Integer> ids = new ArrayList<>();
        for (Integer id : idMap.keySet()) {
            if (idMap.get(id).equals(orderType)) {
                ids.add(id);
            }
        }
        return ids;
    }

    public OrderType getOrderType(int id) {
        return idMap.get(id);
    }

    public void editOrderType(int id, OrderType newType) {
        idMap.put(id, newType);
    }

    public boolean doesOrderExist(int orderID) {
        return idMap.containsKey(orderID);
    }

    public int getNextID() {
        return idCounter++;
    }
}
