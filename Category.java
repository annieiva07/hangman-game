public enum Category {
    ANIMALS("животные"),
    CITIES("города"),
    FOOD("еда");

    private final String name;

    Category(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

}
