import java.util.Scanner;
import java.io.*;

class StudentFile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter Roll No: ");
            int r = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Name: ");
            String n = sc.nextLine();

            System.out.print("Enter Subject: ");
            String s = sc.nextLine();

            System.out.print("Enter Marks: ");
            int m = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter existing file name: ");
            String fname = sc.nextLine();

            FileWriter fw = new FileWriter(fname, true);
            fw.write(r + " " + n + " " + s + " " + m + "\n");
            fw.close();

            FileReader fr = new FileReader(fname);
            BufferedReader br = new BufferedReader(fr);

            String line;
            System.out.println("\nFile Content:");
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
            br.close();
        }
        catch (IOException e) {
            System.out.println("File Error");
        }
    }
}
