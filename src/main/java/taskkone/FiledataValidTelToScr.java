package taskkone;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Pattern;

public class FiledataValidTelToScr {

    private static final Pattern PHONE_PATTERN =
            Pattern.compile("^\\(\\d{3}\\) \\d{3}-\\d{4}$|^\\d{3}-\\d{3}-\\d{4}$");

    private static final Logger LOGGER =
            Logger.getLogger(FiledataValidTelToScr.class.getName());

    public static void printValidPhones(String fileName) {

        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {

            String line;

            while ((line = reader.readLine()) != null) {

                if (PHONE_PATTERN.matcher(line).matches()) {
                    System.out.println(line);

                }
            }
        } catch (IOException e) {
            LOGGER.log(Level.SEVERE, "File processing error", e);
        }
    }

    public static void main(String[] args) {
        printValidPhones("file.txt");
    }

    /*
     *     Завдання 1
     * Дано текстовий файл file.txt, в якому є список номерів телефонів (один рядок -
     * один телефон).
     * Необхідно написати метод, який буде читати файл, і виводити в консоль
     * всі валідні номери телефонів.
     * Телефон вважається валідним, якщо він відповідає одному з двох форматів
     * (x - це одна цифра):
     *
     * (xxx) xxx-xxxx
     * xxx-xxx-xxxx
     * Приклад:
     * Для файлу file.txt з наступним змістом:
     * 987-123-4567
     * 123 456 7890
     * (123) 456-7890
     *
     * Метод повинен вивести на екран:
     * 987-123-4567
     * (123) 456-7890
     */

}
