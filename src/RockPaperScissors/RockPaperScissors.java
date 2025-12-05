package RockPaperScissors;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

public class RockPaperScissors {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        // Ввод имени пользователя
        System.out.print("Enter your name: ");
        String userName = scanner.nextLine();
        System.out.println("Hello, " + userName);

        // Чтение рейтинга из файла rating.txt
        Map<String, Integer> ratings = new HashMap<>();
        int score = 0;
        try {
            File ratingFile = new File("rating.txt");
            Scanner fileScanner = new Scanner(ratingFile);
            while (fileScanner.hasNextLine()) {
                String[] parts = fileScanner.nextLine().split(" ");
                if (parts.length == 2) {
                    ratings.put(parts[0], Integer.parseInt(parts[1]));
                }
            }
            fileScanner.close();
        } catch (FileNotFoundException e) {
            // Если файл не найден, начинаем с нуля
        }

        if (ratings.containsKey(userName)) {
            score = ratings.get(userName);
        }

        // Ввод списка опций
        String optionsInput = scanner.nextLine().trim();
        List<String> options;
        if (optionsInput.isEmpty()) {
            options = Arrays.asList("rock", "paper", "scissors");
        } else {
            options = Arrays.asList(optionsInput.split(","));
            // удаляем лишние пробелы
            options.replaceAll(String::trim);
        }

        System.out.println("Okay, let's start");

        // Основной игровой цикл
        while (true) {
            String userChoice = scanner.nextLine().trim();

            if (userChoice.equals("!exit")) {
                System.out.println("Bye!");
                break;
            }

            if (userChoice.equals("!rating")) {
                System.out.println("Your rating: " + score);
                continue;
            }

            if (!options.contains(userChoice)) {
                System.out.println("Invalid input");
                continue;
            }

            // Выбор компьютера
            String computerChoice = options.get(random.nextInt(options.size()));

            if (userChoice.equals(computerChoice)) {
                System.out.println("There is a draw (" + computerChoice + ")");
                score += 50;
                continue;
            }

            // Определяем проигрыш и победу
            int userIndex = options.indexOf(userChoice);
            List<String> orderedOptions = new ArrayList<>();
            orderedOptions.addAll(options.subList(userIndex + 1, options.size()));
            orderedOptions.addAll(options.subList(0, userIndex));

            int half = orderedOptions.size() / 2;
            List<String> losesToUser = orderedOptions.subList(half, orderedOptions.size());
            // Если компьютер выбрал вариант, который в losesToUser, пользователь проиграл
            if (losesToUser.contains(computerChoice)) {
                System.out.println("Well done. The computer chose " + computerChoice + " and failed");
                score += 100;
            } else {
                System.out.println("Sorry, but the computer chose " + computerChoice);
            }
        }

        scanner.close();
    }
}
