package quickbite.restaurantControllers;

import java.io.IOException;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Label;
import javafx.scene.control.Spinner;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.SpinnerValueFactory.DoubleSpinnerValueFactory;
import quickbite.Main;
import quickbite.restaurant.Restaurant;
import quickbite.restaurant.RestaurantCreator;

public class RestaurantSignUpController {
    @FXML private TextField nameTextField;
    @FXML private TextArea descriptionTextArea;
    @FXML private Spinner<Double> taxSpinner;
    @FXML private Label invalidSignupLabel;

    @FXML
    private void initialize() {
        taxSpinner.setValueFactory(new DoubleSpinnerValueFactory(0.00, 100.00, 10.00, 0.01));
    }
    
    @FXML
    private void handleBackButton() throws IOException {
        Main.setRoot("startMenu");
    }

    @FXML
    private void handleSignUpButton() throws IOException {
        String name = nameTextField.getText();
        String description = descriptionTextArea.getText();
        double taxRate = taxSpinner.getValue();

        if (name.isEmpty() && description.isEmpty()) {
            invalidSignupLabel.setText("Name and description cannot be empty");
        }
        else if (name.isEmpty()) {
            invalidSignupLabel.setText("Name cannot be empty");
        }
        else if (description.isEmpty()) {
            invalidSignupLabel.setText("Description cannot be empty");
        }
        else {
            RestaurantCreator restaurantCreator = new RestaurantCreator();
            Restaurant restaurant = restaurantCreator.createRestaurant(name, description, taxRate);
            if (restaurant == null) {
                invalidSignupLabel.setText("Restaurant name already exists");
                return;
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
