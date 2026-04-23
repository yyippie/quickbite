package quickbite;

import java.io.IOException;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;

public class StartMenuController {

    @FXML
    private void handleRestaurantLoginButton() throws IOException {
        FXMLLoader loader = Main.setRootWithLoader("login");
        LoginController controller = loader.getController();
        controller.setType(UserType.RESTAURANT);
        Main.setTitle("QuickBite: Restaurant Login");

    }

    @FXML
    private void handleUserLoginButton() throws IOException {
        FXMLLoader loader = Main.setRootWithLoader("login");
        LoginController controller = loader.getController();
        controller.setType(UserType.USER);
        Main.setTitle("QuickBite: User Login");
    }

    @FXML
    private void handleRestaurantSignUpButton() throws IOException {
        Main.setRoot("restaurantSignup");
        Main.setTitle("QuickBite: Restaurant Signup");
    }

    @FXML
    private void handleUserSignUpButton() throws IOException {
        throw new UnsupportedOperationException("User signup not implemented yet");
    }

    @FXML
    private void handleAboutButton() throws IOException {
        Main.setRoot("about");
    }

    @FXML
    private void handleExitButton() {
        Platform.exit();
    }
}
