import java.util.Scanner;
import java.io.*;

class FileCount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter file name: ");
        String fname = sc.nextLine();

        int chars = 0, words = 0, lines = 0;

        try {
            BufferedReader br = new BufferedReader(new FileReader(fname));
            String line;

            while ((line = br.readLine()) != null) {
                lines++;
                chars += line.length();
                words += line.split("\\s+").length;
            }

            br.close();

            System.out.println("No. of characters - " + chars);
            System.out.println("No. of lines - " + lines);
            System.out.println("No. of words - " + words);
        }
        catch (IOException e) {
            System.out.println("File Error");
        }
    }
}
