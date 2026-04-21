import java.util.Random;

/**
 * TicTacToe
 * UC2 performs a random toss to decide who plays first and assigns
 * symbols (X or O) to the human and computer accordingly.
 */
public class TicTacTo_uc2 {

    static boolean isHumanTurn;
    static char humanSymbol;
    static char computerSymbol;

    /**
     * Entry point of the program. Executes the toss logic and displays
     * the result of turn and symbol assignment.
     */
    public static void main(String[] args) {
        tossAndAssignSymbols();
        displayTossResult();
    }

    /**
     * Uses random logic to decide the first player and assigns symbols
     * based on the toss outcome. This method initializes the game state.
     */
    static void tossAndAssignSymbols() {
        Random random = new Random();
        
        // Generate a random number: 0 or 1
        int tossResult = random.nextInt(2); 

        // 0 represents Human winning the toss, 1 represents Computer
        if (tossResult == 0) {
            isHumanTurn = true;
            humanSymbol = 'X';      // First player gets 'X'
            computerSymbol = 'O';
        } else {
            isHumanTurn = false;
            computerSymbol = 'X';   // First player gets 'X'
            humanSymbol = 'O';
        }
    }

    /**
     * Displays the toss result, indicating who plays first and which
     * symbol is assigned to each player.
     */
    static void displayTossResult() {
        System.out.println("--- Toss Results ---");
        if (isHumanTurn) {
            System.out.println("Human won the toss! Human plays first.");
        } else {
            System.out.println("Computer won the toss! Computer plays first.");
        }
        
        System.out.println("Human Symbol: " + humanSymbol);
        System.out.println("Computer Symbol: " + computerSymbol);
        System.out.println("--------------------");
    }
}