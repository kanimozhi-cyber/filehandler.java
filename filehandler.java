import java.io.*;
import java.nio.file.*;

public class FileHandler {
    public static void main(String[] args) {
        String fileName = "sample.txt";

        try {
            Files.write(Paths.get(fileName), "Hello CODTECH Internship".getBytes());

            String content = new String(Files.readAllBytes(Paths.get(fileName)));
            System.out.println("File Content: " + content);

            String updatedContent = content + "\nTask-1 Completed Successfully";
            Files.write(Paths.get(fileName), updatedContent.getBytes(), StandardOpenOption.WRITE);

            String finalContent = new String(Files.readAllBytes(Paths.get(fileName)));
            System.out.println("Updated Content: " + finalContent);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
