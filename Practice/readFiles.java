import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;

class readFiles {
    public static void main(String[] args) {
        
        File f1 = new File("readFileTeste.txt");
        try (Scanner sc = new Scanner(f1)) {
            System.out.println("Reading files");
            while (sc.hasNext()) {
                String s = sc.nextLine();
                System.out.println(s);
            }
        } catch (FileNotFoundException e) {
            System.out.println("Error occured: Could not find the file.");
        } finally {
            System.out.println("This ends here");
        }
    }
}