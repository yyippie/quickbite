package quickbite.restaurantControllers;

import java.io.IOException;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import quickbite.LoginController;
import quickbite.Main;
import quickbite.UserType;
import quickbite.orders.OrderType;
import quickbite.restaurant.Restaurant;

public class RestaurantMenuController {
    @FXML private TextField nameTextField;
    @FXML private TextArea descriptionTextArea;
    @FXML private Button openButton;
    @FXML private Button closeButton;

    Restaurant restaurant = null;
    RestaurantMenuModel model = null;

    public void setModel(Restaurant restaurant) {
        this.restaurant = restaurant;
        model = new RestaurantMenuModel(restaurant);
        nameTextField.setText(restaurant.getName());
        descriptionTextArea.setText(restaurant.getDescription());
        boolean isOpen = restaurant.getisOpen();
        if (isOpen) {
            openButton.setDisable(true);
            closeButton.setDisable(false);
        }
        else {
            openButton.setDisable(false);
            closeButton.setDisable(true);
        }
    }

    @FXML
    public void handleLogOutButton() throws IOException {
        FXMLLoader loader = Main.setRootWithLoader("StartMenu");
        LoginController controller = loader.getController();
        controller.setType(UserType.RESTAURANT);
        Main.setTitle("QuickBite: Restaurant Login");
    }

    @FXML
    public void handleOpenButton() {
        openButton.setDisable(true);
        closeButton.setDisable(false);
        model.openRestaurant();
    }

    @FXML
    public void handleCloseButton() {
        openButton.setDisable(false);
        closeButton.setDisable(true);
        model.closeRestaurant();
    }

    @FXML
    public void handleMenuButton() throws IOException {
        throw new UnsupportedOperationException("Menu button not implemented yet");
    }

    @FXML
    public void handleOrdersButton() throws IOException {
        throw new UnsupportedOperationException("Orders button not implemented yet");
    }

    @FXML
    public void handlePendingOrdersButton() throws IOException {
        FXMLLoader loader = Main.setRootWithLoader("restaurantOrdersMenu");
        RestaurantOrdersMenuController controller = loader.getController();
        controller.chooseOrderType(restaurant, OrderType.PENDING);
        Main.setTitle("QuickBite: Pending Orders: " + restaurant.getName());
    }

    @FXML
    public void handlePreparingOrdersButton() throws IOException {
        FXMLLoader loader = Main.setRootWithLoader("restaurantOrdersMenu");
        RestaurantOrdersMenuController controller = loader.getController();
        controller.chooseOrderType(restaurant, OrderType.PREPARING);
        Main.setTitle("QuickBite: Preparing Orders: " + restaurant.getName());
    }

    @FXML
    public void handleCompletedOrdersButton() throws IOException {
        FXMLLoader loader = Main.setRootWithLoader("restaurantOrdersMenu");
        RestaurantOrdersMenuController controller = loader.getController();
        controller.chooseOrderType(restaurant, OrderType.COMPLETED);
        Main.setTitle("QuickBite: Completed Orders: " + restaurant.getName());
    }

    @FXML
    public void handleCancelledOrdersButton() throws IOException {
        FXMLLoader loader = Main.setRootWithLoader("restaurantOrdersMenu");
        RestaurantOrdersMenuController controller = loader.getController();
        controller.chooseOrderType(restaurant, OrderType.CANCELLED);
        Main.setTitle("QuickBite: Cancelled Orders: " + restaurant.getName());
    }

    @FXML
    public void handleSaveButton() {
        model.setName(nameTextField.getText());
        model.setDescription(descriptionTextArea.getText());
        model.saveRestaurant();
    }
}
