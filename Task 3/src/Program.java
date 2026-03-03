public class Program {

    public static void main(String[] args) {
        new Program();
    }
    public Program(){
        GridJumpSolver game = new GridJumpSolver();

        // TEST 1: Random Grid
        System.out.println("--- TEST 1: RANDOM GRID ---");
        game.generateRandomGrid();

        if (game.solve(0, 0, 0)) {
            game.displayGrid();
        } else {
            System.out.println("No path found for this random grid.");
        }


        // TEST 2: Manual Known Success
        System.out.println("\n--- TEST 2: KNOWN SUCCESS ---");

        int[][] manualGrid = {
                {1,1,1},
                {1,1,1},
                {1,1,1}
        };

        game.setManualGrid(manualGrid);

        if (game.solve(0,0,0)) {
            game.displayGrid();
        } else {
            System.out.println("No path found.");
        }

    }
}
