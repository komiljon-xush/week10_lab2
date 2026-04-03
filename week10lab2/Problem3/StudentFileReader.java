package Problem3;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class StudentFileReader {
    public static void main(String[] args) {
        File doc = new File("students.txt");
        int count = 0;

        try (Scanner input = new Scanner(doc)) {
            System.out.printf("%-20s %-10s %-20s%n", "Name", "GPA", "Major");


            while (input.hasNext()) {
                String firstName = input.next();
                String lastName = input.next();
                double gpa = input.nextDouble();
                String major = input.next();

                System.out.printf("%-20s %-10.2f %-20s%n", (firstName + " " + lastName), gpa, major);
                count++;
            }

            System.out.println("Total students: " + count);

        } catch (FileNotFoundException e) {
            System.out.println("Error: The file 'students.txt' was not found.");
        } catch (Exception e) {
            System.out.println("An error occurred: " + e.getMessage());
        }
    }
}