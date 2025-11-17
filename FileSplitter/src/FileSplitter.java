import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class FileSplitter {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {

            System.out.print("Masukkan nama file (misal: input.txt): ");
            String fileName = scanner.nextLine();


            StringBuilder content = new StringBuilder();
            BufferedReader reader = new BufferedReader(new FileReader(fileName));
            String line;

            while ((line = reader.readLine()) != null) {
                content.append(line).append("\n");
            }
            reader.close();


            System.out.print("Ingin dibagi menjadi berapa bagian? ");
            int parts = scanner.nextInt();


            Queue<String> queue = new LinkedList<>();

            String text = content.toString();
            int length = text.length();
            int perPart = length / parts;
            int start = 0;

            for (int i = 0; i < parts; i++) {
                int end = (i == parts - 1) ? length : start + perPart;
                String chunk = text.substring(start, end);
                queue.add(chunk);
                start = end;
            }


            System.out.println("\n=== HASIL PEMOTONGAN FILE ===");
            int index = 1;
            while (!queue.isEmpty()) {
                System.out.println("\n--- Bagian " + index + " ---");
                System.out.println(queue.poll());
                index++;
            }

        } catch (IOException e) {
            System.out.println("File tidak ditemukan atau terjadi error!");
        }
    }
}
