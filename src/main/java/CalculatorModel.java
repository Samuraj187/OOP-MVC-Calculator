import net.objecthunter.exp4j.Expression;
import net.objecthunter.exp4j.ExpressionBuilder;

import java.io.*;
import java.nio.file.*;
import java.util.*;

public class CalculatorModel {
    private final String defaultHistoryFile = "default_history.txt";
    private List<String> historyList;

    public CalculatorModel() {
        historyList = new ArrayList<>();
    }

    public void loadHistory() {
        File file = new File(defaultHistoryFile);
        if (file.exists()) {
            try (BufferedReader br = new BufferedReader(new FileReader(file))) {
                String line;
                while ((line = br.readLine()) != null) {
                    historyList.add(line);
                }
            } catch (IOException e) {
                System.out.println("Ошибка чтения истории.");
            }
        }
    }

    private void saveToDefaultHistory(String record) {
        historyList.add(record);
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(defaultHistoryFile, true))) {
            bw.write(record);
            bw.newLine();
        } catch (IOException e) {
            System.out.println("Не удалось сохранить в файл истории.");
        }
    }

    public String getHistory() {
        if (historyList.isEmpty()) return "История пуста.";
        StringBuilder sb = new StringBuilder();
        for (String s : historyList) {
            sb.append(s).append("\n");
        }
        return sb.toString();
    }

    //  Библиотека EXP4J
    public String calculateAndSave(String expression) {
        try {
            // Подготавливаем строку. exp4j использует символ ^ для степени
            String preparedEx = expression.replace(",", ".")
                    .replace("**", "^")
                    .replace(" ", "");

            // Вызываем библиотеку exp4j для просчета любой математики
            Expression exp = new ExpressionBuilder(preparedEx).build();
            double result = exp.evaluate();

            // Убираем лишние нули после запятой, если число целое
            String finalResult;
            if (result == (long) result) {
                finalResult = String.format("%d", (long) result);
            } else {
                finalResult = String.format("%s", result);
            }

            // Сохраняем и отдаем
            String record = expression + " = " + finalResult;
            saveToDefaultHistory(record);
            return finalResult;

        } catch (Exception e) {
            return "Ошибка! Проверь синтаксис (Детали: " + e.getMessage() + ")";
        }
    }

    public String exportHistory(String pathInput) {
        String finalPath = defaultHistoryFile;
        File currentDir = new File(System.getProperty("user.dir"));

        if (pathInput == null || pathInput.trim().isEmpty()) {
            return "Файл истории хранится тут: " + new File(defaultHistoryFile).getAbsolutePath();
        }

        pathInput = pathInput.trim();
        File inputCheck = new File(pathInput);

        try {
            if (pathInput.matches("^.*\\.(txt|log|md)$") && !pathInput.contains("/") && !pathInput.contains("\\")) {
                finalPath = new File(currentDir, pathInput).getAbsolutePath();
            } else if (inputCheck.isDirectory() || (!pathInput.contains(".") && pathInput.contains("\\"))) {
                finalPath = new File(pathInput, "log.log").getAbsolutePath();
            } else if (inputCheck.isAbsolute()) {
                finalPath = pathInput;
            } else {
                finalPath = new File(currentDir, pathInput + ".txt").getAbsolutePath();
            }

            Files.write(Paths.get(finalPath), historyList);
            return "Успешно сохранено в: " + finalPath;
        } catch (IOException e) {
            return "Ошибка при сохранении: " + e.getMessage();
        }
    }

    public String exportSingleEquation(String equation) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("selected_equations.log", true))) {
            bw.write(equation);
            bw.newLine();
            return "Уравнение добавлено в selected_equations.log";
        } catch (IOException e) {
            return "Ошибка сохранения. " + e.getMessage();
        }
    }
}