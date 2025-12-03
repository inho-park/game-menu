package menu.lotto.controller;

import menu.controller.Controller;
import menu.lotto.domain.Amount;
import menu.lotto.domain.Bonus;
import menu.lotto.domain.PlayerLotto;
import menu.lotto.domain.WinningLotto;
import menu.lotto.service.LottoService;
import menu.lotto.view.InputView;
import menu.lotto.view.OutputView;

import java.util.List;

public class LottoController implements Controller {
    private final InputView inputView = new InputView();
    private final OutputView outputView = new OutputView();
    private LottoService lottoService;

    public void run() {
        try {
            lottoService = new LottoService();
            Amount amount = setPlayerLotto();
            WinningLotto winningLotto = inputView.getWinningLotto();
            Bonus bonus = inputView.getBonus(winningLotto);
            List<List<Integer>> result = lottoService.getResult(winningLotto, bonus);
            outputView.printFinalResult(result, amount);
        } catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
    }

    private Amount setPlayerLotto() {
        Amount amount = inputView.getAmount();
        PlayerLotto playerlotto = lottoService.getPlayerLotto(amount);
        outputView.writeLottoList(playerlotto);
        return amount;
    }
}
