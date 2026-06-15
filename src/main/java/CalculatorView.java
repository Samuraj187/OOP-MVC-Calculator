import java.util.Scanner;

public class CalculatorView {
    private Scanner scanner;

    public CalculatorView() {
        scanner = new Scanner(System.in);
    }

    public void showMenu() {
        System.out.println("\n=== КАЛЬКУЛЯТОР (MVC) ===");
        System.out.println("1. Посчитать уравнение");
        System.out.println("2. Посмотреть историю (сохраненную)");
        System.out.println("3. Экспорт истории в отдельный файл");
        System.out.println("4. Экспорт конкретного уравнения");
        System.out.println("5. Выход");
        System.out.print("Выбери действие: ");
    }

    public String getUserInput() {
        return scanner.nextLine();
    }

    public void showMessage(String message) {
        System.out.println(message);
    }
}