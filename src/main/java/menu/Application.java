package menu;

import menu.conf.MenuManager;
import menu.controller.Controller;
import menu.view.InputView;

public class Application {
    public static void main(String[] args) {
        InputView inputView = new InputView();
        String input = inputView.getInput();
        MenuManager manager = new MenuManager(input);
        Controller controller = manager.getController();
        if (controller != null) {
            controller.run();
        }
    }

}
