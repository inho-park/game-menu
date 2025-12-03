package menu.racingcar.controller;

import menu.controller.Controller;
import menu.racingcar.service.RacingcarService;
import menu.racingcar.view.InputView;
import menu.racingcar.view.ResultView;

public class RacingcarController implements Controller {
    private final InputView inputView = new InputView();
    private final ResultView resultView = new ResultView();
    private final RacingcarService racingcarService = new RacingcarService();

    public void run() {
        try {
            String names = inputView.getName();
            String count = inputView.getCount();
            resultView.printResult(racingcarService.getResult(names, count));
        } catch (IllegalArgumentException e) {
            throw e;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
