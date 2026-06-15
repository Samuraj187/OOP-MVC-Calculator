public class CalculatorController {
    private CalculatorModel model;
    private CalculatorView view;

    public CalculatorController(CalculatorModel model, CalculatorView view) {
        this.model = model;
        this.view = view;
        model.loadHistory();
    }

    public void startApplication() {
        boolean isRunning = true;

        while (isRunning) {
            view.showMenu();
            String choice = view.getUserInput();

            switch (choice) {
                case "1":
                    view.showMessage("Введи уравнение (например: (7+8*23/2.5)*23) или напиши 'назад':");
                    String equation = view.getUserInput();
                    if (!equation.equalsIgnoreCase("назад")) {
                        String resultMsg = model.calculateAndSave(equation);
                        view.showMessage("Результат: " + resultMsg);
                    }
                    break;
                case "2":
                    view.showMessage("--- История ---");
                    view.showMessage(model.getHistory());
                    break;
                case "3":
                    view.showMessage("Введи путь/имя файла для сохранения (или оставь пустым):");
                    String pathInput = view.getUserInput();
                    view.showMessage(model.exportHistory(pathInput));
                    break;
                case "4":
                    view.showMessage("Введи конкретное уравнение для сохранения в лог:");
                    String eqToSave = view.getUserInput();
                    view.showMessage(model.exportSingleEquation(eqToSave));
                    break;
                case "5":
                    view.showMessage("До связи! Выходим...");
                    isRunning = false;
                    break;
                default:
                    view.showMessage("Ой! Такой кнопки нет. Попробуй еще раз.");
            }
        }
    }
}