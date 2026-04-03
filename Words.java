import java.util.Random;

public class Words {
    private final Random random = new Random();

    private String[] animalsEasy = { "жираф", "кот", "тигр", "лев", "заяц" };
    private String[] animalsEasyHints = {
            "Высокое животное с длинной шеей",
            "Домашний питомец, любит молоко",
            "Большая полосатая кошка",
            "Царь зверей",
            "говорят ... - побегайчик"
    };

    private String[] animalsMedium = { "зебра", "бегемот", "медведь", "обезьяна", "черепаха" };
    private String[] animalsMediumHints = {
            "Черно-белая лошадь",
            "Большое водное животное",
            "Любит мед, спит зимой",
            "Животное, похожее на человека",
            "Носит панцирь на спине"
    };

    private String[] animalsHard = { "крокодил", "капибара", "бурундук", "динозавр", "шимпанзе" };
    private String[] animalsHardHints = {
            "Крупная хищная рептилия",
            "Самый большой грызун в мире",
            "Маленький полосатый грызун",
            "Доисторическое животное",
            "говорят ... - бананини"
    };

    private String[] citiesEasy = { "уфа", "орел", "сочи", "пенза", "минск" };
    private String[] citiesEasyHints = {
            "Столица Башкортостана",
            "Город в Центральной России, назван в честь птицы",
            "Курортный город на Черном море",
            "Город на реке Сура",
            "Столица Беларуси"
    };

    private String[] citiesMedium = { "москва", "казань", "лондон", "ростов", "рыбинск" };
    private String[] citiesMediumHints = {
            "Столица России",
            "Столица Татарстана",
            "Столица Великобритании",
            "Город-порт на Дону",
            "Город на Волге"
    };

    private String[] citiesHard = { "воронеж", "сыктывкар", "краснодар", "барселона", "вашингтон" };
    private String[] citiesHardHints = {
            "Город в Черноземье",
            "Столица Республики Коми",
            "Столица Кубани",
            "Город в Испании",
            "Столица США"
    };

    private String[] foodEasy = { "сыр", "каша", "блин", "лапша", "банан" };
    private String[] foodEasyHints = {
            "Молочный продукт",
            "Завтрак из крупы",
            "Тонкая выпечка на сковороде",
            "Макаронное изделие",
            "Желтый тропический фрукт"
    };

    private String[] foodMedium = { "яблоко", "пельмени", "колбаса", "творог", "ежевика" };
    private String[] foodMediumHints = {
            "Фрукт, бывает разных цветов",
            "Блюдо с мясной начинкой в тесте",
            "Мясной продукт",
            "Кисломолочный продукт",
            "Лесная ягода"
    };

    private String[] foodHard = { "апельсин", "мармелад", "земляника", "мороженое", "шампиньоны" };
    private String[] foodHardHints = {
            "Цитрусовый фрукт оранжевого цвета",
            "Сладкое желейное лакомство",
            "Маленькая лесная ягода",
            "Холодный сладкий десерт",
            "Съедобные грибы"
    };

    // количество слов во всех категориях
    public int getWordCount() {
        return animalsEasy.length + animalsMedium.length + animalsHard.length
                + citiesEasy.length + citiesMedium.length + citiesHard.length
                + foodEasy.length + foodMedium.length + foodHard.length;
    }

    // делаем массив со всеми словами
    private String[] getAllWords() {
        String[] allwords = new String[getWordCount()];
        int index = 0;

        for (String animal : animalsEasy) { allwords[index++] = animal; }
        for (String animal : animalsMedium) { allwords[index++] = animal; }
        for (String animal : animalsHard) { allwords[index++] = animal; }

        for (String city : citiesEasy) { allwords[index++] = city; }
        for (String city : citiesMedium) { allwords[index++] = city; }
        for (String city : citiesHard) { allwords[index++] = city; }

        for (String eda : foodEasy) { allwords[index++] = eda; }
        for (String eda : foodMedium) { allwords[index++] = eda; }
        for (String eda : foodHard) { allwords[index++] = eda; }

        return allwords;
    }

    // выбираем случайное слово из всех категорий
    public String getRandomWord() {
        String[] allwords = getAllWords();
        int index = random.nextInt(allwords.length);
        return allwords[index];
    }

    // делаем массив со всеми категориями
    public String[] getCategories() {
        return new String[] {"животные", "города", "еда"};
    }

    // объединяем несколько массивов в один
    private String[] allmassivs(String[]... arrays) {
        int len = 0;
        for (String[] arr : arrays) {
            len += arr.length;
        }
        String[] res = new String[len];
        int index = 0;
        for (String[] arr : arrays) {
            for (String item : arr) {
                res[index++] = item;
            }
        }
        return res;
    }

    // делаем массив со всеми словами из категории
    public String[] getWordsInCategory(String category) {
        category = category.toLowerCase();
        if (category.equals("животные")) {
            return allmassivs(animalsEasy, animalsMedium, animalsHard);
        }
        if (category.equals("города")) {
            return allmassivs(citiesEasy, citiesMedium, citiesHard);
        }
        if (category.equals("еда")) {
            return allmassivs(foodEasy, foodMedium, foodHard);
        }
        return new String[0];
    }

    // выбрать случайное слово с учетом категории сложности
    public String getRandomWord(String category, Complexity complexity) {
        category = category.toLowerCase();

        if (category.equals("животные")) {
            if (complexity == Complexity.EASY) {
                return animalsEasy[random.nextInt(animalsEasy.length)];
            } else if (complexity == Complexity.MEDIUM) {
                return animalsMedium[random.nextInt(animalsMedium.length)];
            } else {
                return animalsHard[random.nextInt(animalsHard.length)];
            }
        } else if (category.equals("города")) {
            if (complexity == Complexity.EASY) {
                return citiesEasy[random.nextInt(citiesEasy.length)];
            } else if (complexity == Complexity.MEDIUM) {
                return citiesMedium[random.nextInt(citiesMedium.length)];
            } else {
                return citiesHard[random.nextInt(citiesHard.length)];
            }
        } else if (category.equals("еда")) {
            if (complexity == Complexity.EASY) {
                return foodEasy[random.nextInt(foodEasy.length)];
            } else if (complexity == Complexity.MEDIUM) {
                return foodMedium[random.nextInt(foodMedium.length)];
            } else {
                return foodHard[random.nextInt(foodHard.length)];
            }
        }
        return getRandomWord(); // если категория не нашли
    }

    // получаем подсказку для слова
    public String getHint(String word, String category, Complexity complexity) {
        word = word.toLowerCase();
        category = category.toLowerCase();

        if (category.equals("животные")) {
            if (complexity == Complexity.EASY) {
                for (int i = 0; i < animalsEasy.length; i++) {
                    if (animalsEasy[i].equals(word)) {
                        return animalsEasyHints[i];
                    }
                }
            } else if (complexity == Complexity.MEDIUM) {
                for (int i = 0; i < animalsMedium.length; i++) {
                    if (animalsMedium[i].equals(word)) {
                        return animalsMediumHints[i];
                    }
                }
            } else if (complexity == Complexity.HARD) {
                for (int i = 0; i < animalsHard.length; i++) {
                    if (animalsHard[i].equals(word)) {
                        return animalsHardHints[i];
                    }
                }
            }
        }
        else if (category.equals("города")) {
            if (complexity == Complexity.EASY) {
                for (int i = 0; i < citiesEasy.length; i++) {
                    if (citiesEasy[i].equals(word)) {
                        return citiesEasyHints[i];
                    }
                }
            } else if (complexity == Complexity.MEDIUM) {
                for (int i = 0; i < citiesMedium.length; i++) {
                    if (citiesMedium[i].equals(word)) {
                        return citiesMediumHints[i];
                    }
                }
            } else if (complexity == Complexity.HARD) {
                for (int i = 0; i < citiesHard.length; i++) {
                    if (citiesHard[i].equals(word)) {
                        return citiesHardHints[i];
                    }
                }
            }
        }
        else if (category.equals("еда")) {
            if (complexity == Complexity.EASY) {
                for (int i = 0; i < foodEasy.length; i++) {
                    if (foodEasy[i].equals(word)) {
                        return foodEasyHints[i];
                    }
                }
            } else if (complexity == Complexity.MEDIUM) {
                for (int i = 0; i < foodMedium.length; i++) {
                    if (foodMedium[i].equals(word)) {
                        return foodMediumHints[i];
                    }
                }
            } else if (complexity == Complexity.HARD) {
                for (int i = 0; i < foodHard.length; i++) {
                    if (foodHard[i].equals(word)) {
                        return foodHardHints[i];
                    }
                }
            }
        }

        return "Сори сегодня без подсказок, думай сам";

    }
}
