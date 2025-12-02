package menu.calculator.view;

import static menu.calculator.message.InputMessage.INPUT_ADDITION_MESSAGE;

import camp.nextstep.edu.missionutils.Console;

public class InputView {
    public String getInput() {
        System.out.println(INPUT_ADDITION_MESSAGE.getMessage());
        return Console.readLine();
    }
}
