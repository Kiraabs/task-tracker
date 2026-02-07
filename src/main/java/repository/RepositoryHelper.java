package repository;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

class RepositoryHelper {
    private static final String FILE_NAME = "tasks.json";

    static void save(String data) throws IOException {
        FileWriter fw = new FileWriter(FILE_NAME);
        fw.write(data);
        fw.close();
    }

    static String load() throws IOException {
        File file = new File(FILE_NAME);
        StringBuilder data = new StringBuilder();
        Scanner reader = new Scanner(file);
        while (reader.hasNextLine()) {
            data.append(reader.nextLine());
        }
        reader.close();
        return data.toString();
    }
}
