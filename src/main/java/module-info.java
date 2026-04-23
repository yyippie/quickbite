module quickbite {
    requires transitive javafx.controls;
    requires transitive javafx.fxml;
 
    opens quickbite to javafx.fxml;
    exports quickbite;
}
