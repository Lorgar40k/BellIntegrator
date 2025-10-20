import java.util.*;

public class EmployeeStats {
    public static void main(String[] args) {
        // Таблица как List<Map<String, String>>
        List<Map<String, String>> employees = List.of(
                Map.of("Имя", "Кирилл", "Возраст", "26", "Должность", "Middle java dev", "Зарплата", "150000 руб"),
                Map.of("Имя", "Виталий", "Возраст", "28", "Должность", "Senior java automation QA", "Зарплата", "2000$"),
                Map.of("Имя", "Александр", "Возраст", "31", "Должность", "junior functional tester", "Зарплата", "50000 руб"),
                Map.of("Имя", "Дементий", "Возраст", "35", "Должность", "dev-ops", "Зарплата", "1500$")
        );

        // 1. Имена сотрудников младше 30
        System.out.println("Сотрудники младше 30:");
        employees.stream()
                .filter(e -> Integer.parseInt(e.get("Возраст")) < 30)
                .map(e -> e.get("Имя"))
                .forEach(System.out::println);

        // 2. Имена сотрудников с зарплатой в рублях
        System.out.println("\nСотрудники с зарплатой в рублях:");
        employees.stream()
                .filter(e -> e.get("Зарплата").contains("руб"))
                .map(e -> e.get("Имя"))
                .forEach(System.out::println);

        // 3. Средний возраст сотрудников
        double averageAge = employees.stream()
                .mapToInt(e -> Integer.parseInt(e.get("Возраст")))
                .average()
                .orElse(0);
        System.out.printf("%nСредний возраст сотрудников: %.1f%n", averageAge);
    }
}
