package task3TextfileCountFreqAndOut;
/*Завдання 3
Напишіть метод, який буде рахувати частоту кожного слова у файлі words.txt.
Вважаємо що:
words.txt містить лише слова в нижньому регістрі, розділені пробілом
Кожне слово містить лише літери в нижньому регістрі
Слова розділені одним або декількома пробілами, або переносом рядка
Приклад:
Для файлу words.txt із вмістом:
the day is sunny the the
the sunny is is

Метод повинен повернути результат на кшталт:
the 4
is 3
sunny 2
day 1

Увага
Результат виводу в консоль повинен бути відсортований за частотою
(спочатку йдуть слова, що зустрічаються найчастіше)
*/

import java.io.*;
import java.util.*;

public class WordFrequency {

    public static void main(String[] args) {
        try {
            Map<String, Integer> freq = countWords("words.txt");
            printSorted(freq);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static Map<String, Integer> countWords(String fileName) throws IOException {

        Map<String, Integer> map = new HashMap<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] words = line.split("\\s+");

                for (String word : words) {
                    if (word.isEmpty()) continue;

                    map.put(word, map.getOrDefault(word, 0) + 1);
                }
            }
        }

        return map;
    }

    public static void printSorted(Map<String, Integer> map) {

        List<Map.Entry<String, Integer>> list = new ArrayList<>(map.entrySet());

        list.sort((a, b) -> b.getValue().compareTo(a.getValue()));

        for (Map.Entry<String, Integer> entry : list) {
            System.out.println(entry.getKey() + " " + entry.getValue());
        }
    }
}