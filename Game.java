public class Game {
    private final String word_to_guess; // слово, которое нужно угадать
    private final String category; // категория слова
    private final Complexity complexity; // уровень сложности

    private int still_attempt; // кол-во оставшихся попыток
    private int maxi_attempt; // максимальное кол-во попыток

    private char[] guessWord; // массив для букв, которые угадали
    private char[] wrongLetters; // массив для неправильных букв
    private int count_wrongLetters; // колв-во неправильных букв в массиве

    private boolean gameWin; // победа или поражение
    private boolean gameOver; // игра закончилась

    private String hint; // подсказка

    public Game(String word_to_guess, String category, Complexity complexity, String hint) {
        this.word_to_guess = word_to_guess.toLowerCase();
        this.category = category;
        this.complexity = complexity;
        this.hint = hint;

        this.maxi_attempt = complexity.getMaxi_attempt();
        this.still_attempt = maxi_attempt;

        this.guessWord = new char[word_to_guess.length()];
        for (int i = 0; i < guessWord.length; i++) {
            guessWord[i] = '_';
        }
        this.wrongLetters = new char[maxi_attempt];
        this.count_wrongLetters = 0;

        this.gameWin = false;
        this.gameOver = false;
    }

    public String getHint() {
        return hint;
    }

    // проверяем угадали ли слово
    public boolean isWordGuessed() {
        for (int i = 0; i < guessWord.length; i++) {
            if (guessWord[i] == '_') {
                return false;
            }
        }
        return true;
    }

    public boolean guessLetter(char letter) {
        if (gameOver) {
            return false;
        }

        letter = Character.toLowerCase(letter);

        if (letterUsed(letter)) {
            return false;
        }

        boolean letter_found = false;

        // ищем букву в слове
        for (int i = 0; i < word_to_guess.length(); i++) {
            if (word_to_guess.charAt(i) == letter) {
                guessWord[i] = letter;
                letter_found = true;
            }
        }

        if (letter_found) {
            if (isWordGuessed()) {
                gameWin = true;
                gameOver = true;
            }
        } else {
            // если букву не нашли
            if (count_wrongLetters < maxi_attempt) {
                wrongLetters[count_wrongLetters] = letter;
                count_wrongLetters++;
            }
            still_attempt--; // теперь уменьшаем попытки

            // проверим не проиграли ли в игре
            if (still_attempt <= 0) {
                gameOver = true;
                gameWin = false;
            }
        }
        return letter_found;
    }

    private boolean letterUsed(char letter) {
        letter = Character.toLowerCase(letter);

        // есть ли эта буква в уже разгаданных буквах
        for (char c : guessWord) {
            if (c == letter) {
                return true;
            }
        }

        // есть ли эта буква в неправильных буквах
        for (int i = 0; i < count_wrongLetters; i++) {
            if (wrongLetters[i] == letter) {
                return true;
            }
        }
        return false;
    }

    // получаем текущее слово типо ___а__
    public String getCurrentWord() {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < guessWord.length; i++) {
            result.append(guessWord[i]);
            if (i < guessWord.length - 1) {
                result.append(' ');
            }
        }
        return result.toString();
    }

    // получаем строку с неправильными буквами
    public String getWrongLettersString() {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < count_wrongLetters; i++) {
            result.append(wrongLetters[i]);
            if (i < count_wrongLetters - 1) {
                result.append(' ');
            }
        }
        return result.toString();
    }


    public String getWordToGuess() {
        return word_to_guess;
    }

    public String getCategory() {
        return category;
    }

    public Complexity getComplexity() {
        return complexity;
    }

    public int getMaxiAttempt() {
        return maxi_attempt;
    }

    public int getStillAttempt() {
        return still_attempt;
    }

    public boolean isGameWin() {
        return gameWin;
    }

    public boolean isGameOver() {
        return gameOver;
    }


}












