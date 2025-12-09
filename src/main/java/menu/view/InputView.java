package menu.view;

import camp.nextstep.edu.missionutils.Console;

import static menu.message.InputMessage.INPUT_GUIDE_MESSAGE;

public class InputView {
    public String getInput() {
        System.out.println(INPUT_GUIDE_MESSAGE.getMessage());
        return Console.readLine();
    }
}
