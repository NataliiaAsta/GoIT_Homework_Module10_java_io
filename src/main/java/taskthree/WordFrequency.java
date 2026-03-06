package taskthree;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

public class WordFrequency {

    private static final Logger LOGGER =
            Logger.getLogger(WordFrequency.class.getName());

    public static void main(String[] args) {
        try {
            printSorted(countWords("words.txt"));
        } catch (IOException e) {
            LOGGER.log(Level.SEVERE, "File processing error", e);
        }
    }

    public static Map<String, Integer> countWords(String fileName) throws IOException {

        Map<String, Integer> map = new HashMap<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] words = line.split("\\s+");

                for (String word : words) {
                    if (word.isEmpty()) {
                        continue;
                    }

                    map.put(word, map.getOrDefault(word, 0) + 1);
                }
            }
        }

        return map;
    }

    public static void printSorted(Map<String, Integer> map) {

        List<Map.Entry<String, Integer>> list = new ArrayList<>(map.entrySet());

        // другой вариантсортировки
        // list.sort(Map.Entry.<String, Integer>comparingByValue().reversed());
        list.sort((a, b) -> b.getValue().compareTo(a.getValue()));

        for (Map.Entry<String, Integer> entry : list) {
            System.out.printf("%s %d%n", entry.getKey(), entry.getValue());
        }
    }

    /*
    * Завдання 3
    * Напишіть метод, який буде рахувати частоту кожного слова у файлі words.txt.
    * Вважаємо що:
    * words.txt містить лише слова в нижньому регістрі, розділені пробілом
    * Кожне слово містить лише літери в нижньому регістрі
    * Слова розділені одним або декількома пробілами, або переносом рядка
    * Приклад:
    * Для файлу words.txt із вмістом:
    * the day is sunny the the
    * the sunny is is
    * Метод повинен повернути результат на кшталт:
    * the 4
    * is 3
    * sunny 2
    * day 1
    * Увага
    * Результат виводу в консоль повинен бути відсортований за частотою
    * (спочатку йдуть слова, що зустрічаються найчастіше)
    */

}
