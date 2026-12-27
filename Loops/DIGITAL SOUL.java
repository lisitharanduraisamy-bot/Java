
import java.util.*;

public class DigitalSoul {

    public static void main(String[] args) throws InterruptedException {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        String[] souls = {
            "THE SILENT GENIUS",
            "THE FEARLESS DREAMER",
            "THE UNKNOWN LEGEND",
            "THE CREATIVE REBEL",
            "THE FUTURE ARCHITECT",
            "THE UNSTOPPABLE MIND"
        };

        String[] quotes = {
            "Your silence is preparing a revolution.",
            "You were born to create, not to follow.",
            "The world hasn't discovered you yet.",
            "Your imagination has no boundaries.",
            "Your future is your greatest invention.",
            "Impossible is just an unfinished idea."
        };

        System.out.println("==================================");
        System.out.println("       DIGITAL SOUL.exe");
        System.out.println("==================================");

        System.out.print("\nEnter your name: ");
        String name = sc.nextLine();

        System.out.println("\nWelcome, " + name + "!");
        System.out.println("Initializing personality scanner...");

        for (int i = 0; i < 5; i++) {
            Thread.sleep(500);
            System.out.print("▓");
        }

        System.out.println("\n\nAnswer honestly!");

        String[] questions = {
            "1. Choose your power: ",
            "2. Choose your world: ",
            "3. Choose your weapon: ",
            "4. Choose your destination: ",
            "5. Choose your greatest strength: "
        };

        String[][] options = {
            {"Intelligence", "Strength", "Creativity", "Invisibility"},
            {"Future", "Past", "Dream World", "Universe"},
            {"Knowledge", "Sword", "Technology", "Words"},
            {"Mountains", "Space", "Unknown City", "Ocean"},
            {"Courage", "Patience", "Imagination", "Discipline"}
        };

        int score = 0;

        for (int i = 0; i < questions.length; i++) {
            System.out.println("\n" + questions[i]);

            for (int j = 0; j < 4; j++) {
                System.out.println((j + 1) + ". " + options[i][j]);
            }

            System.out.print("Your choice (1-4): ");
            int choice = sc.nextInt();

            while (choice < 1 || choice > 4) {
                System.out.print("Invalid! Choose 1-4: ");
                choice = sc.nextInt();
            }

            score += choice * (i + 2);
        }

        int identity = score % 6;

        System.out.println("\n\nAnalyzing your digital soul...");

        for (int i = 0; i < 4; i++) {
            Thread.sleep(600);
            System.out.println("Scanning " + (i + 1) + "...");
        }

        System.out.println("\n==================================");
        System.out.println("         SCAN COMPLETE");
        System.out.println("==================================");

        System.out.println("NAME       : " + name);
        System.out.println("SOUL TYPE  : " + souls[identity]);
        System.out.println("SOUL CODE  : DS-" + (1000 + random.nextInt(9000)));
        System.out.println("ENERGY     : " + (score * 7) + "%");

        System.out.println("\nYOUR MESSAGE:");
        System.out.println(quotes[identity]);

        System.out.println("\n==================================");
        System.out.println("     YOUR STORY IS UNWRITTEN");
        System.out.println("==================================");

        sc.close();
    }
}
