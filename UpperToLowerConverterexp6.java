/* Create a program that reads a text file and writes its contents into another file, converting all uppercase letters to lowercase.
Requirements:
Use FileReader and FileWriter.
Use BufferedReader and BufferedWriter for efficiency.
Handle character encoding issues.*/

import java.io.*;

public class UpperToLowerConverterexp6 {
    public static void main(String[] args) {

        String inputFile = "input.txt"; // Source file
        String outputFile = "output.txt"; // Destination file

        try (BufferedReader reader = new BufferedReader(new FileReader(inputFile));
                BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile))) {

            String line;
            while ((line = reader.readLine()) != null) {
                writer.write(line.toLowerCase()); // Convert to lowercase
                writer.newLine();
            }

            System.out.println("Conversion completed. Check the file: " + outputFile);

        } catch (FileNotFoundException e) {
            System.out.println("Source file not found: " + inputFile);
        } catch (IOException e) {
            System.out.println("Error reading/writing file: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
