import java.util.Scanner;

public class Task7 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter sentence: ");
        StringBuilder sentence = new StringBuilder(scanner.nextLine());

        int i = 0;
        while (i < sentence.length()) {
            if (sentence.charAt(i) == ' ') {
                sentence.deleteCharAt(i); // i не увеличиваем: следующий символ сдвинулся на место i
            } else {
                i++;
            }
        }

        System.out.println("Result: " + sentence);
        scanner.close();
    }
}
