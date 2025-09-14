import java.util.Scanner;
import java.util.Random;

public class StonePaperScissor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();
        boolean playAgain = true;

        System.out.println("Welcome to Stone-Paper-Scissor Game!");

        while(playAgain) {
                System.out.println("1 for Stone");
                System.out.println("2 for Paper");
                System.out.println("3 for Scissor");

            System.out.print("Enter your choice: ");

            int userChoice = sc.nextInt();

            if (userChoice < 1 || userChoice > 3) {
                System.out.println("Invalid choice! Please select 1, 2, or 3.");
                continue;
            }

            int computerChoice = random.nextInt(3) + 1;

                System.out.println("You chose: " + choiceName(userChoice));
                System.out.println("Computer chose: " + choiceName(computerChoice));

            if (userChoice == computerChoice) {
                System.out.println("It's a Draw!");
            } else if ((userChoice == 1 && computerChoice == 3) ||
                    (userChoice == 2 && computerChoice == 1) ||
                    (userChoice == 3 && computerChoice == 2)) {
                System.out.println("You Win! 🎉");
            } else {
                System.out.println("Computer Wins! 🤖");
            }

            System.out.print("\nDo you want to play again? (y/n): ");
            char again = sc.next().toUpperCase().charAt(0);
            if (again == 'N') {
                playAgain = false;
                System.out.println("Thanks for playing! Goodbye 👋");
            }
        }
        sc.close();
    }
    public static String choiceName(int choice) {
        switch (choice) {
            case 1: return "Stone";
            case 2: return "Paper";
            case 3: return "Scissor";
            default: return "Invalid";
        }
    }
}

