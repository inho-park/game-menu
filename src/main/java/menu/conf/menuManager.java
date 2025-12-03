package menu.conf;

import static menu.message.ErrorMessage.NUMBER_FORMAT_ERROR_MESSAGE;
import static menu.message.ErrorMessage.NUMBER_INVALID_ERROR_MESSAGE;

import menu.calculator.controller.CalculatorController;
import menu.controller.Controller;
import menu.lotto.controller.LottoController;
import menu.racingcar.controller.RacingcarController;

public class menuManager {
    final private int [] numCheckList = {1, 2, 3, 0};
    private Controller controller;

    public menuManager(String input) {
        try {
            int num = Integer.parseInt(input);
            validCheckNum(num);
            selectMenu(num);
        } catch (NumberFormatException e) {
            throw new RuntimeException(NUMBER_FORMAT_ERROR_MESSAGE.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public Controller getController() {
        return controller;
    }

    private void validCheckNum(int num) {
        for (int i : numCheckList) {
            if (num == i) return;
        }
        throw new RuntimeException(NUMBER_INVALID_ERROR_MESSAGE.getMessage());
    }

    private void selectMenu(int num) {
        switch (num) {
            case 1:
                controller = new CalculatorController();
            case 2:
                controller = new RacingcarController();
            case 3:
                controller = new LottoController();
        }
    }
}
