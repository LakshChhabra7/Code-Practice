import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;

class readFiles {
    public static void main(String[] args) {
        try {
            File f1 = new File("readFileTeste.txt");
            Scanner s = new Scanner(f1);
            System.out.println("Reading files");
            while (s.hasNext()) {
                String sc = s.nextLine();
                System.out.println(sc);
            }
        } catch (FileNotFoundException e) {
            System.out.println("Error occured: " + e);
        }
    }
}