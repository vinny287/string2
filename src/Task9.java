import java.util.Scanner;

public class Task9 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StringBuilder text = new StringBuilder("Hello");
        boolean running = true;

        while (running) {
            System.out.println();
            System.out.println("===== TEXT EDITOR =====");
            System.out.println("1. Append text");
            System.out.println("2. Insert text");
            System.out.println("3. Delete character");
            System.out.println("4. Reverse text");
            System.out.println("5. Show text");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Please enter a number from 1 to 6.");
                scanner.next();
                continue;
            }
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter text to append: ");
                    text.append(scanner.nextLine());
                    break;
                case 2:
                    System.out.print("Enter position (0-" + text.length() + "): ");
                    int position = scanner.nextInt();
                    scanner.nextLine();
                    if (position < 0 || position > text.length()) {
                        System.out.println("Invalid position.");
                    } else {
                        System.out.print("Enter text to insert: ");
                        text.insert(position, scanner.nextLine());
                    }
                    break;
                case 3:
                    if (text.length() == 0) {
                        System.out.println("The text is empty.");
                        break;
                    }
                    System.out.print("Enter index (0-" + (text.length() - 1) + "): ");
                    int index = scanner.nextInt();
                    scanner.nextLine();
                    if (index < 0 || index >= text.length()) {
                        System.out.println("Invalid index.");
                    } else {
                        text.deleteCharAt(index);
                    }
                    break;
                case 4:
                    text.reverse();
                    break;
                case 5:
                    System.out.println("Current text: " + text);
                    break;
                case 6:
                    running = false;
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option. Choose 1-6.");
            }
        }
        scanner.close();
    }
}
