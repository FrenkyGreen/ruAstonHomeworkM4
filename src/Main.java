import java.util.Map;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Map<Integer, Runnable> app = Map.of(
                1, DeadlockExample::run,
                2, LivelockExample::run,
                3, AlternatingThreads::run
        );

        Scanner scanner = new Scanner(System.in);

        System.out.println("\nВыберите демонстрацию (программа \"зависнет\"):");
        System.out.println("1 - Deadlock");
        System.out.println("2 - Livelock");
        System.out.println("3 - Чередование потоков");

        System.out.print("Ваш выбор: ");

        int choice;

        while (true) {
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Введите число!");
                continue;
            }

            Runnable action = app.get(choice);

            if (action != null) {
                action.run();
                break;
            } else {
                System.out.println("Неверный выбор!");
            }
        }

        scanner.close();
    }
}