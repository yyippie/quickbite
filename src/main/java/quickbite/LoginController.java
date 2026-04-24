package quickbite;

import java.io.IOException;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import quickbite.restaurant.Restaurant;
import quickbite.restaurant.RestaurantCreator;
import quickbite.restaurantControllers.RestaurantMenuController;

public class LoginController {
    private UserType type;
    @FXML private Label loginTitleLabel;
    @FXML private Label nameLabel;
    @FXML private TextField nameTextField;
    @FXML private Label invalidLoginLabel;

    public void setType(UserType type) {
        this.type = type;
        loginTitleLabel.setText(type + " Login");
        nameLabel.setText(type + " name: ");
    }

    public UserType getType() {
        return type;
    }

    @FXML
    private void handleBackButton() throws IOException {
        Main.setRoot("startMenu");
    }

    @FXML
    private void handleLoginButton() throws IOException {
        if (nameTextField.getText().isEmpty()) {
            invalidLoginLabel.setText("Name cannot be empty");
        }
        else {
            String name = nameTextField.getText();

            if (type == UserType.USER) {
                throw new UnsupportedOperationException("User login not implemented yet");
            } 
            else if (type == UserType.RESTAURANT) {
                RestaurantCreator restaurantCreator = new RestaurantCreator();
                Restaurant restaurant = restaurantCreator.login(name);
                if (restaurant == null) {
                    invalidLoginLabel.setText("Restaurant does not exist");
                }
                else {
                    FXMLLoader loader = Main.setRootWithLoader("restaurantMenu");
                    RestaurantMenuController controller = loader.getController();
                    controller.setModel(restaurant);
                    Main.setTitle("QuickBite: Restaurant: " + restaurant.getName());
                }
            }
        }
    }
}
