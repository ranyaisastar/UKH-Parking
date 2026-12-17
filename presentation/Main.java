
package presentation;

import controller.UserController;

public class Main {

    public static void main(String[] args) {
        UserController.main(args);
        addButton(menu, "Manage Vehicles", () -> CarScreen.open(userId));
    }
}
