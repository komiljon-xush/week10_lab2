package Problem3;

import java.io.File;
import java.io.PrintWriter;
import java.io.IOException;

public class StudentFileWriter {
    public static void main(String[] args) {
        File doc = new File("students.txt");

        if (doc.exists()) {
            System.out.println("Warning: students.txt already exists.");
        }

        try (PrintWriter writer = new PrintWriter(doc)) {
            writer.println("Ali Karimov 3.17 ComputerScience");
            writer.println("Odilov Nodirbek 3.28 ComputerScience");
            writer.println("Qurbonov Abbos 3.37 ComputerScience");
            writer.println("Kozimov Abdulloh 3.48 ComputerScience");
            writer.println("Xushnudov Komiljon 3.59 ComputerScience");

            System.out.println("File written successfully.");
        } catch (IOException e) {
            System.out.println("An error occurred while writing to the file: " + e.getMessage());
        }
    }
}