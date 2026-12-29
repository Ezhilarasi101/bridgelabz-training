import java.util.Scanner;

public class RockPaperScissors {

    public static String findComputerChoice() {

        int choice = (int) (Math.random() * 3);

        if (choice == 0) {
            return "Rock";
        } else if (choice == 1) {
            return "Paper";
        } else {
            return "Scissors";
        }
    }

    public static String findWinner(
            String playerChoice, String computerChoice) {

        if (playerChoice.equals(computerChoice)) {
            return "Draw";
        }

        if (playerChoice.equals("Rock")
                && computerChoice.equals("Scissors")) {
            return "Player";
        }

        if (playerChoice.equals("Paper")
                && computerChoice.equals("Rock")) {
            return "Player";
        }

        if (playerChoice.equals("Scissors")
                && computerChoice.equals("Paper")) {
            return "Player";
        }

        return "Computer";
    }

    public static String[][] calculateStatistics(
            int playerWins, int computerWins, int draws, int totalGames) {

        double playerPercentage =
                Math.round((double) playerWins / totalGames * 10000.0) / 100.0;

        double computerPercentage =
                Math.round((double) computerWins / totalGames * 10000.0) / 100.0;

        double drawPercentage =
                Math.round((double) draws / totalGames * 10000.0) / 100.0;

        String[][] statistics = {
            {"Player", String.valueOf(playerWins),
                    String.valueOf(playerPercentage) + "%"},
            {"Computer", String.valueOf(computerWins),
                    String.valueOf(computerPercentage) + "%"},
            {"Draw", String.valueOf(draws),
                    String.valueOf(drawPercentage) + "%"}
        };

        return statistics;
    }

    public static void displayResults(
            String[][] gameResults, String[][] statistics) {

        System.out.println("\nGAME RESULTS");

        System.out.println("Game\tPlayer\t\tComputer\tWinner");

        for (int i = 0; i < gameResults.length; i++) {

            System.out.println((i + 1) + "\t"
                    + gameResults[i][0] + "\t\t"
                    + gameResults[i][1] + "\t\t"
                    + gameResults[i][2]);
        }

        System.out.println("\nFINAL STATISTICS");

        System.out.println("Category\tWins\tPercentage");

        for (int i = 0; i < statistics.length; i++) {

            System.out.println(statistics[i][0] + "\t\t"
                    + statistics[i][1] + "\t"
                    + statistics[i][2]);
        }
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of games: ");
        int numberOfGames = scanner.nextInt();

        if (numberOfGames <= 0) {
            System.out.println("Number of games must be positive.");
            scanner.close();
            return;
        }

        String[][] gameResults = new String[numberOfGames][3];

        int playerWins = 0;
        int computerWins = 0;
        int draws = 0;

        for (int i = 0; i < numberOfGames; i++) {

            System.out.println("\nGame " + (i + 1));

            System.out.println("1. Rock");
            System.out.println("2. Paper");
            System.out.println("3. Scissors");

            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();

            if (choice < 1 || choice > 3) {
                System.out.println("Invalid choice. Try again.");
                i--;
                continue;
            }

            String playerChoice;

            if (choice == 1) {
                playerChoice = "Rock";
            } else if (choice == 2) {
                playerChoice = "Paper";
            } else {
                playerChoice = "Scissors";
            }

            String computerChoice = findComputerChoice();

            String winner = findWinner(
                    playerChoice, computerChoice);

            gameResults[i][0] = playerChoice;
            gameResults[i][1] = computerChoice;
            gameResults[i][2] = winner;

            if (winner.equals("Player")) {
                playerWins++;
            } else if (winner.equals("Computer")) {
                computerWins++;
            } else {
                draws++;
            }

            System.out.println("Player: " + playerChoice);
            System.out.println("Computer: " + computerChoice);
            System.out.println("Winner: " + winner);
        }

        String[][] statistics = calculateStatistics(
                playerWins, computerWins, draws, numberOfGames);

        displayResults(gameResults, statistics);

        scanner.close();
    }
}