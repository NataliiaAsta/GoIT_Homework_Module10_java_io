package taskktwo;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Main {

    private static final Logger LOGGER = Logger.getLogger(Main.class.getName());

    public static void main(String[] args) {

        List<User> users = new ArrayList<>();
        File file = new File("file2.txt");

        if (!file.exists() || !file.isFile()) {
            System.err.println("File not found: " + file.getPath());
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file));
                FileWriter writer = new FileWriter("user.json")) {
            String line;

            reader.readLine(); // пропускаем заголовок

            while ((line = reader.readLine()) != null) {

                String[] parts = line.split("\\s+");

                String name = parts[0];
                int age = Integer.parseInt(parts[1]);

                users.add(new User(name, age));
            }
            writeJson(users, writer);

        } catch (IOException e) {
            LOGGER.log(Level.SEVERE, "File processing error", e);
        }
    }

    private static void writeJson(List<User> users, Writer writer) throws IOException {

        Gson gson = new GsonBuilder()
                .setPrettyPrinting()
                .create();
        gson.toJson(users, writer);
    }

    /*
     * Завдання 2
     * Є текстовий файл file2.txt. Необхідно прочитати файл, перетворити його
     * в список об'єктів типу User, і записати їх у новий файл user.json.
     *
     * Формат файлу:
     * перший рядок - заголовок, кожний наступний рядок - окремий об'єкт,
     * кожна колонка розділена пробілом
     *
     * Приклад:
     * Для файлу file2.txt із вмістом:
     * name age
     * alice 21
     * ryan 30
     *
     * необхідно створити наступний файл user.json:
     * [
     * {
     *   "name": "alice",
     *   "age":21
     * },
     * {
     *    "name": "ryan",
     *    "age":30
     * }
     * ]
     */

}
