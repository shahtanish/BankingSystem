package util;

import java.io.FileWriter;
import java.io.IOException;

public class FileManager {

    public static void save(String text) {

        try {

            FileWriter writer =
                    new FileWriter("transactions.txt", true);

            writer.write(text + "\n");

            writer.close();

        }

        catch (IOException e) {

            System.out.println("Unable to save file.");

        }

    }

}