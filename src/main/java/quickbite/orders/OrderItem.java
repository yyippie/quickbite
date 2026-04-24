package quickbite.orders;

import java.math.BigDecimal;

public class OrderItem {
    private final String name;
    private final int quantity;
    private final String modifications;
    private final BigDecimal price;
    private final BigDecimal subTotal;

    public OrderItem(String name, int quantity, String modifications, BigDecimal price) {
        this.name = name;
        this.quantity = quantity;
        this.modifications = modifications;
        this.price = price;
        this.subTotal = price.multiply(BigDecimal.valueOf(quantity));
    }

    public String getName() {return name;}
    public int getQuantity() {return quantity;}
    public String getModifications() {return modifications;}
    public BigDecimal getPrice() {return price;}
    public BigDecimal getSubTotal() {return subTotal;}

    public String getNameModifications() {
       String tempNameModifications = name;
        if (modifications != "") {
            tempNameModifications += "\n (" + modifications + ")";
        }
        return tempNameModifications;
    }

    public String getQuantityString() {
        return String.valueOf(quantity);
    }

    public String getPriceString() {
        return "$" + price.toString();
    }

}
