package quickbite;

import java.io.IOException;

import javafx.fxml.FXML;

public class AboutController {
    @FXML
    private void handleBackButton() throws IOException {
        Main.setRoot("startMenu");
    }
}
