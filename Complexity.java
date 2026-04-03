import java.util.Random;

public enum Complexity {
    EASY("Легкий", 10, 3, 5),
    MEDIUM("Средний", 6, 5, 8),
    HARD("Сложный",4, 8, 12);

    private static final Random random = new Random();

    private final String name; // название уровня сложности
    private final int maxi_attempt; // max число попыток
    private final int mini_len; // min длина слова
    private final int maxi_len; // max длина слова

    Complexity(String name, int maxi_attempt, int mini_len, int maxi_len) {
        this.name = name;
        this.maxi_attempt = maxi_attempt;
        this.mini_len = mini_len;
        this.maxi_len = maxi_len;
    }

    public String getName() {
        return name;
    }
    public int getMaxi_attempt() {
        return maxi_attempt;
    }
    public int getMini_len() {
        return mini_len;
    }
    public int getMaxi_len() {
        return maxi_len;
    }

    // выбираем случайный уровень сложности
    public static Complexity getRandom() {
        Complexity[] values = values();
        return values[random.nextInt(values.length)];
    }

    // получаем уровень сложности по названию
    public static Complexity fromName(String name) {
        for (Complexity comp : values()) {
            if (comp.getName().equalsIgnoreCase(name)) {
                return comp;
            }
        }
        return MEDIUM; // это будет уровень по умолчанию
    }

    // получаем уровень сложности по индексу
    public static Complexity index(int index) {
        Complexity[] all_levels = values();
        if (index >= 0 && index < all_levels.length) {
            return all_levels[index];
        }
        return MEDIUM; // это будет уровень по умолчанию
    }

    // показываем описания уровня
    public String getDescription() {
        return name + ": " + maxi_attempt + " попыток, слова " + mini_len + "-" + maxi_len + " букв";
    }

    // названия всех уровней
    public static String[] getAllNames() {
        Complexity[] levels = values();
        String[] names = new String[levels.length];
        for (int i = 0; i < levels.length; i++) {
            names[i] = levels[i].getName();
        }
        return names;
    }
}
