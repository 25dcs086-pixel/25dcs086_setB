package kitchen.model;

public final class Menu {

    private Menu() {
    }

    public static int price(String item) throws ItemUnavailableException {

        switch(item.toLowerCase()) {

            case "pizza":
                return 300;

            case "pasta":
                return 250;

            case "soup":
                return 150;

            default:
                throw new ItemUnavailableException(item);
        }
    }
}