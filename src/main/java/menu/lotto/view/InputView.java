package menu.lotto.view;

import camp.nextstep.edu.missionutils.Console;
import menu.lotto.domain.Amount;
import menu.lotto.domain.Bonus;
import menu.lotto.domain.WinningLotto;

import static menu.lotto.message.InputMessage.*;

public class InputView {
    public Amount getAmount() {
        printMessage(AMOUNT_INPUT_MESSAGE.getMessage());
        String amountInput = Console.readLine();
        return new Amount(amountInput);
    }

    public WinningLotto getWinningLotto() {
        printMessage(LOTTO_INPUT_MESSAGE.getMessage());
        String winningLottoInput = Console.readLine();
        return new WinningLotto(winningLottoInput);
    }

    public Bonus getBonus(WinningLotto winningLotto) {
        printMessage(BONUS_INPUT_MESSAGE.getMessage());
        String bonusInput = Console.readLine();
        return new Bonus(bonusInput, winningLotto);
    }

    private void printMessage(String message) {
        System.out.println(message);
    }
}
