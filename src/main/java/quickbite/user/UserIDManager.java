package quickbite.user;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;

public class UserIDManager {
    private int userID;
    private String file;
    private Path filePath;
    private HashMap<Integer, String> idMap;

    public UserIDManager() {
        this.userID = 0;
        this.file = "Users/userIDs.txt";
        this.filePath = Path.of(file);
        this.idMap = new HashMap<>();
        loadUserIDs();
    }

    private void loadUserIDs() {
        if (Files.exists(filePath)) {
            try (BufferedReader br = new BufferedReader(new FileReader(file))) {
                String line;
                while((line = br.readLine()) != null) {
                    String[] parts = line.split("\0");
                    int id = Integer.parseInt(parts[0]);
                    String userName = parts[1];
                    idMap.put(id, userName);
                    throw new UnsupportedOperationException("finish implementing userFileHandler");
                }
            } 
            catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public int generateUserID(String userName) {
        userID++;
        idMap.put(userID, userName);
        saveUserIDs();
        return userID;
    }

    private void saveUserIDs() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {
            for (Integer id : idMap.keySet()) {
                bw.write(id + "\0" + idMap.get(id).toString());
                bw.newLine();
            }
        } 
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    public String getUserName(int userID) {
        return idMap.get(userID);
    }
}
