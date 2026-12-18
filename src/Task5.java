import java.util.Scanner;

public class Task5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter word: ");
        String word = scanner.nextLine();

        StringBuilder builder = new StringBuilder(word);
        builder.reverse();

        System.out.println("Original: " + word); // бонус
        System.out.println("Reversed: " + builder);
        scanner.close();
    }
}
