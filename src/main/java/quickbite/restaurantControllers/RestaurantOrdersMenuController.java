package quickbite.restaurantControllers;

import java.io.IOException;

import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import quickbite.Main;
import quickbite.orders.Order;
import quickbite.orders.OrderItem;
import quickbite.orders.OrderType;
import quickbite.restaurant.Restaurant;

public class RestaurantOrdersMenuController {
    @FXML private Label customerNameLabel;
    @FXML private VBox dropdownMenu;
    @FXML private Button nextButton;
    @FXML private Label orderDateLabel;
    @FXML private Label orderIDlabel;
    @FXML private ComboBox<String> orderStatusComboBox;
    @FXML private TableView<OrderItem> orderItemsTable;
    @FXML private TableColumn<OrderItem, String> nameTableColumn;
    @FXML private TableColumn<OrderItem, String> quantityTableColumn;
    @FXML private TableColumn<OrderItem, String> priceTableColumn;
    @FXML private Label ordersLabel;
    @FXML private Button previousButton;
    @FXML private Label restaurantNameLabel;
    @FXML private Button saveButton;
    @FXML private Label subTotalLabel;
    @FXML private Label taxAmountLabel;
    @FXML private Label taxSubTotalLabel;
    @FXML private Label totalLabel;
    @FXML private Label cardTypeLabel;
    @FXML private Label cardNumberLabel;
    @FXML private Label numeratorOrderNumberLabel;
    @FXML private Label denominatorOrderNumberLabel;

    RestaurantOrdersMenuModel model = null;
    Order currentOrder = null;
    Restaurant restaurant = null;

    public void chooseOrderType(Restaurant restaurant, OrderType type) {
        model = new RestaurantOrdersMenuModel(restaurant.getRestaurantID(), type);
        loadCurrentOrder();
        updateButtons();
        updatePageNumber();
    }

    public void loadCurrentOrder() {
        updateButtons();
        updatePageNumber();
        currentOrder = model.getCurrentOrder();
        if (currentOrder == null) {
            customerNameLabel.setText("No orders of this type.");
            orderDateLabel.setText("");
            orderIDlabel.setText("");
            orderStatusComboBox.getItems().clear();
            orderStatusComboBox.setDisable(true);
            orderItemsTable.getItems().clear();
            subTotalLabel.setText("");
            taxAmountLabel.setText("");
            taxSubTotalLabel.setText("");
            totalLabel.setText("");
        }
        else {
            customerNameLabel.setText("Customer: " + currentOrder.getCustomerID());
            orderDateLabel.setText("Order Date: " + currentOrder.getOrderDate());
            orderIDlabel.setText("Order ID: " + currentOrder.getOrderID());
            orderStatusComboBox.getItems().clear();
            for (OrderType type : OrderType.values()) {
                orderStatusComboBox.getItems().add(type.toString());
            }
            orderStatusComboBox.setValue(currentOrder.getOrderType().toString());
            orderStatusComboBox.setDisable(false);
            nameTableColumn.setCellValueFactory(new PropertyValueFactory<>("nameModifications"));
            quantityTableColumn.setCellValueFactory(new PropertyValueFactory<>("quantity"));
            priceTableColumn.setCellValueFactory(new PropertyValueFactory<>("priceString"));
            ObservableList<OrderItem> orderItems = model.getObservableOrders();
            orderItemsTable.setItems(orderItems);
            subTotalLabel.setText(currentOrder.getSubTotal().toPlainString());
            taxAmountLabel.setText("Tax Rate: " + currentOrder.getTaxRate());
            taxSubTotalLabel.setText(currentOrder.getTaxSubTotal().toPlainString());
            totalLabel.setText(currentOrder.getGrandTotal().toPlainString());
            cardTypeLabel.setText(currentOrder.getCardType().toString());
            cardNumberLabel.setText(currentOrder.getCardNumber());
        }

    }

    private void updateButtons() {
        if (model.hasNextOrder()) {
            nextButton.setDisable(false);
        } else {
            nextButton.setDisable(true);
        }
        if (model.hasPreviousOrder()) {
            previousButton.setDisable(false);
        } else {
            previousButton.setDisable(true);
        }
    }

    private void updatePageNumber() {
        int currentIndex = model.getCurrentOrderIndex() + 1;
        int totalOrders = model.getTotalOrders();
        numeratorOrderNumberLabel.setText(String.valueOf(currentIndex));
        denominatorOrderNumberLabel.setText(String.valueOf(totalOrders));
    }

    @FXML
    public void handleNextButton() {
        Order tempOrder = model.getNextOrder();
        if (tempOrder != null) {
            loadCurrentOrder();
        }
        throw new RuntimeException("No next order available.");
    }

    @FXML
    public void handleOrderStatusComboBox() {
        String selectedStatus = orderStatusComboBox.getValue();
        OrderType newType = OrderType.valueOf(selectedStatus);
        model.setCurrentOrderType(newType);
    }

    @FXML
    public void handlePreviousButton() {
        Order tempOrder = model.getPreviousOrder();
        if (tempOrder != null) {
            loadCurrentOrder();
        }
        throw new RuntimeException("No previous order available.");
    }

    @FXML
    public void handleBackButton() throws IOException {
        FXMLLoader loader = Main.setRootWithLoader("restaurantMenu");
        RestaurantMenuController controller = loader.getController();
        controller.setModel(restaurant);
        Main.setTitle("QuickBite: Restaurant: " + restaurant.getName());
    }

    @FXML
    public void handleSaveButton() {
        model.saveCurrentOrder();

    }

}

