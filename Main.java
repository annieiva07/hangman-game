import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final Words words = new Words();

    public static void main(String[] args) {
        System.out.println("Как круто, что тебе нечем зяняться, и ты решил поиграть в виселицу \n");

        boolean playAgain = true;

        while (playAgain) {
            Complexity complexity = chooseComplexity();
            String category = chooseCategory();

            // Получаем случайное слово
            String word = words.getRandomWord(category, complexity);
            String hint = words.getHint(word, category, complexity);

            Game game = new Game(word, category, complexity, hint); // создаем саму игру

            playGame(game); // здесь вся игра
            showResult(game); // Результат игры

            playAgain = askToPlayAgain(); // здесь мы спращиваем хочешь ли ты сыграть еще раз
            // ЧЕ РЕАЛЬНО ЧТО ЛИ
        }

        System.out.println("Спасибо за игру! Адьес, амигос, аривидерчи!!!!");
        scanner.close();
    }

    private static Complexity chooseComplexity() {
        System.out.println("Выберите уровень сложности:");
        String[] levelNames = Complexity.getAllNames();

        for (int i = 0; i < levelNames.length; i++) {
            Complexity level = Complexity.index(i);
            System.out.println((i + 1) + ". " + level.getDescription());
        }

        int choice = 0;
        while (choice < 1 || choice > levelNames.length) {
            System.out.print("Ваш выбор (1-" + levelNames.length + "): ");
            try {
                choice = Integer.parseInt(scanner.nextLine());
                if (choice < 1 || choice > levelNames.length) {
                    System.out.println("Введите число от 1 до " + levelNames.length);
                }
            } catch (NumberFormatException e) {
                System.out.println("Введите корректное число.");
            }
        }

        return Complexity.index(choice - 1);
    }

    private static String chooseCategory() {
        System.out.println("\nВыберите категорию:");
        String[] categories = words.getCategories();

        for (int i = 0; i < categories.length; i++) {
            System.out.println((i + 1) + ". " + categories[i]);
        }

        int choice = 0;
        while (choice < 1 || choice > categories.length) {
            System.out.print("Ваш выбор (1-" + categories.length + "): ");
            try {
                choice = Integer.parseInt(scanner.nextLine());
                if (choice < 1 || choice > categories.length) {
                    System.out.println("Введите число от 1 до " + categories.length);
                }
            } catch (NumberFormatException e) {
                System.out.println("Введите корректное число.");
            }
        }

        return categories[choice - 1];
    }

    private static void playGame(Game game) {
        System.out.println("\n=== НАЧАЛО ИГРЫ ===");
        System.out.println("Категория: " + game.getCategory());
        System.out.println("Сложность: " + game.getComplexity().getName());
        System.out.println("Попыток: " + game.getMaxiAttempt());
        System.out.println();

        while (!game.isGameOver()) {
            displayGameState(game);

            // Получаем букву от пользователя
            char letter = getLetterFromUser();

            // Пробуем угадать букву
            boolean correct = game.guessLetter(letter);

            if (correct) {
                System.out.println("Сююююдаааа! Буква '" + letter + "' есть в слове.");
            } else {
                System.out.println("Сорян подписчики, сорян фанаты! Буквы '" + letter + "' нет в слове.");
            }

            // Проверяем, нужно ли давать подсказку
            if (game.getStillAttempt() <= game.getMaxiAttempt() / 2 && game.getStillAttempt() > 0) {
                System.out.print("Хотите подсказку? (да/нет): ");
                String answer = scanner.nextLine().toLowerCase();
                if (answer.equals("да") || answer.equals("д") || answer.equals("y") || answer.equals("yes")) {
                    System.out.println("Подсказка: " + game.getHint());
                }
            }

            System.out.println();
        }
    }

    private static void displayGameState(Game game) {
        // Показываем виселицу
        String hangman = Visualization.getHangman(game.getStillAttempt(), game.getMaxiAttempt());
        System.out.println(hangman);

        // Показываем текущее состояние слова
        System.out.println("Слово: " + game.getCurrentWord());
        System.out.println("Осталось попыток: " + game.getStillAttempt() + "/" + game.getMaxiAttempt());

        // Показываем неправильные буквы, если они есть
        String wrongLetters = game.getWrongLettersString();
        if (!wrongLetters.isEmpty()) {
            System.out.println("Неверные буквы: " + wrongLetters);
        }
        System.out.println();
    }

    private static char getLetterFromUser() {
        char letter = ' ';
        boolean validInput = false;

        while (!validInput) {
            System.out.print("Введите букву: ");
            String input = scanner.nextLine().trim();

            if (input.length() != 1) {
                System.out.println("Введите только одну букву!");
                continue;
            }
            letter = input.charAt(0);

            if (!Character.isLetter(letter)) {
                System.out.println("Введите букву (не цифру и не символ)!");
                continue;
            }

            // Проверяем, что это русская буква
            if (!isRussianLetter(letter)) {
                System.out.println("Используйте русские буквы!");
                continue;
            }

            validInput = true;
        }
        return letter;
    }

    private static boolean isRussianLetter(char c) {
        c = Character.toLowerCase(c);
        return (c >= 'а' && c <= 'я') || c == 'ё';
    }

    private static void showResult(Game game) {
        System.out.println("\nGAME OVER");
        System.out.println(Visualization.getHangman(game.getStillAttempt(), game.getMaxiAttempt()));

        if (game.isGameWin()) {
            System.out.println("THE WINNER TAKES IT ALL (вы выиграли)");
            System.out.println("Слово: " + game.getWordToGuess());
        } else {
            System.out.println("THE LOSERS'S STANDING SMALL (вы проиграли)");
            System.out.println("Загаданное слово было: " + game.getWordToGuess());
        }

        System.out.println("Категория: " + game.getCategory());
        System.out.println("Осталось попыток: " + game.getStillAttempt());
        System.out.println();
    }

    private static boolean askToPlayAgain() {
        System.out.print("Хотите сыграть еще раз? (да/нет): ");
        String answer = scanner.nextLine().toLowerCase().trim();

        return answer.equals("да") || answer.equals("д") || answer.equals("y") || answer.equals("yes");
    }
}