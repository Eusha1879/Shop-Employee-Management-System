
package departmentstore.enums;

public enum MenuOption {

    SORT(1),
    SEARCH(2),
    ADD_RECORD(3),
    BINARY_TREE(4),
    EXIT(5);

    private int number;

    // Constructor
    MenuOption(int number) {
        this.number = number;
    }

    public int getNumber() {
        return number;
    }

    // Find the menu option chosen by the user
    public static MenuOption fromNumber(int choice) {

        for (MenuOption option : MenuOption.values()) {

            if (option.getNumber() == choice) {
                return option;
            }
        }

        return null;
    }
}
