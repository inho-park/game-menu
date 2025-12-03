package menu.calculator.controller;

import menu.calculator.service.CalculatorService;
import menu.calculator.view.InputView;
import menu.calculator.view.ResultView;
import menu.controller.Controller;

public class CalculatorController implements Controller {
    private final InputView inputView = new InputView();
    private final ResultView resultView = new ResultView();
    private final CalculatorService calculatorService = new CalculatorService();

    /**
     * main()에서 호출
     * View 및 덧셈 로직 호출
     */
    public void run() {
        try {
            String input = inputView.getInput();
            resultView.printResult(calculatorService.calculate(input));
        } catch (IllegalArgumentException e) {
            throw e;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
