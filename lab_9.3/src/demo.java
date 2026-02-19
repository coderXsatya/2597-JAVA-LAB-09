import java.io.*;

class CompareBinaryFiles {
    public static void main(String[] args) {

        try {
            FileInputStream f1 = new FileInputStream("file1.bin");
            FileInputStream f2 = new FileInputStream("file2.bin");

            int b1, b2;
            int pos = 1;
            boolean equal = true;

            while ((b1 = f1.read()) != -1 && (b2 = f2.read()) != -1) {
                if (b1 != b2) {
                    equal = false;
                    System.out.println("Two files are not equal: byte position at which two files differ is " + pos);
                    break;
                }
                pos++;
            }

            if (equal)
                System.out.println("Two files are equal");

            f1.close();
            f2.close();
        }
        catch (IOException e) {
            System.out.println("File Error");
        }
    }
}
