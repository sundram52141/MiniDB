import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        InMemoryDatabase<String> db = new InMemoryDatabase<>();
        TTLCleaner cleaner = new TTLCleaner(db);
        cleaner.start();

        Scanner sc = new Scanner(System.in);
        System.out.println("Mini DB Started. Enter commands:");

        while (true) {
            String input = sc.nextLine();
            try {
                Command cmd = CommandParser.parse(input);
                if (cmd.getType() == CommandType.EXIT) {
                    System.out.println("Exiting...");
                    cleaner.stopCleaner();
                    break;
                }
                new Thread(new CommandExecutor(cmd, db)).start();
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        sc.close();
    }
}

