import java.util.Random;

public class GridJumpSolver {
    private int[][] grid;

    private boolean[][] visited;

    private char[][] pathDirections;
    private int nSideLength;//Instead of repeatedly checking the length of the 2D array, we have a quick, single value to reference for our boundaries and loops.


    private int pathLength = 0;



    public void generateRandomGrid(){
        Random random  = new Random();
        this.nSideLength = random.nextInt(9) + 1;

        this.grid = new int[nSideLength][nSideLength];

         this.visited =new boolean[nSideLength][nSideLength];
         this.pathDirections = new char[nSideLength][nSideLength];

         for (int i = 0; i < nSideLength; i++) {

             for (int j = 0; j < nSideLength; j++) {

                 grid[i][j] = random.nextInt(nSideLength - 1) + 1;
             }
         }

    }
    public boolean solve(int r, int c, int currentPathLength) {
        // 1. SUCCESS: Are we at the bottom-right corner?
        if (r == nSideLength - 1 && c == nSideLength - 1) {
            pathDirections[r][c] = '*'; // Mark the end
            this.pathLength = currentPathLength;
            return true;
        }

        // 2. FAIL: Are we out of bounds OR have we been here before?

        if (r < 0 || r >= nSideLength || c < 0 || c >= nSideLength || visited[r][c]) {
            return false;
        }
        // 3. Mark this spot as visited so we don't loop back
        visited[r][c] = true;
        int jump = grid[r][c];



        // 4. TRY ALL 4 DIRECTIONS
        // Move Right


        if(solve(r, c + jump,currentPathLength + 1)) {
            pathDirections[r][c]='R';
             return  true;
        }
        // Move Down
        if (solve(r + jump, c, currentPathLength + 1)) {
            pathDirections[r][c] = 'D';
            return true;
        }
        // Move Left
        if (solve(r, c - jump, currentPathLength + 1)) {
            pathDirections[r][c] = 'L';
            return true;
        }
        // Move Up
        if (solve(r - jump, c, currentPathLength + 1)) {
            pathDirections[r][c] = 'U';
            return true;
        }

        // 5. BACKTRACK: If none of the jumps worked, this cell is a dead end
        return false;
    }
    public void displayGrid() {
        for (int i = 0; i < nSideLength; i++) {

            for (int j = 0; j < nSideLength; j++) {

                String out = String.valueOf(grid[i][j]);
                // If we have a direction for this cell, add it to the string
                if (pathDirections[i][j] != '\0') {
                    out += pathDirections[i][j];
                }
                System.out.print(out + "\t");
            }
            System.out.println();
        }
        System.out.println("Path length = " + pathLength);
    }
    public void setManualGrid(int[][] manualGrid) {
        this.nSideLength = manualGrid.length;
        this.grid = manualGrid;
        this.visited = new boolean[nSideLength][nSideLength];
        this.pathDirections = new char[nSideLength][nSideLength];
        this.pathLength = 0;
    }
}
