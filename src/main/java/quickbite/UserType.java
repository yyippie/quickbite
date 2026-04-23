package quickbite;

public enum UserType {
    USER("User"),
    RESTAURANT("Restaurant");
    
    private final String name;

    UserType(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return name;
    }
}
