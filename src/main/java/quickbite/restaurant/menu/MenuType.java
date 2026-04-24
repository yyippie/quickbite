package quickbite.restaurant.menu;

public enum MenuType {
    APPETIZER("Appetizer"),
    ENTREE("Entree"),
    DESSERT("Dessert"),
    DRINK("Drink"),
    COMBO("Combo");

    private final String name;

    MenuType(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return name;
    }
}
