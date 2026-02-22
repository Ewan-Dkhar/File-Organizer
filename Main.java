import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter the directory path: ");
            FileScanner fs = new FileScanner(sc.nextLine());
            fs.scanDirectory();
        }
    }
}