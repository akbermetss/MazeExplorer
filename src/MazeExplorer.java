import java.util.Scanner;
public class MazeExplorer {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[][] maze = {
                {1, 1, 1, 1, 1, 1, 1, 1, 1, 1},
                {1, 0, 0, 0, 1, 0, 0, 0, 0, 1},
                {1, 1, 1, 0, 1, 0, 1, 1, 0, 1},
                {1, 0, 0, 0, 0, 0, 1, 0, 0, 1},
                {1, 0, 1, 1, 1, 1, 1, 0, 1, 1},
                {1, 0, 0, 1, 0, 0, 1, 0, 0, 1},
                {1, 1, 0, 0, 0, 1, 1, 1, 1, 1},
                {1, 0, 0, 1, 0, 0, 0, 0, 2, 1},
                {1, 1, 1, 1, 1, 1, 1, 1, 1, 1}
        };
        int playerRow = 1;
        int playerCol = 1;
        int moves = 0;
        boolean playing = true;
        System.out.println("Welcome to Maze Explorer!");
        while (playing) {
            displayMaze(maze, playerRow, playerCol, moves);
            System.out.println("U - Up");
            System.out.println("D - Down");
            System.out.println("L - Left");
            System.out.println("R - Right");
            System.out.println("Q - Quit");
            System.out.print("Enter your move: ");
            String command = input.nextLine().toLowerCase();
            if (command.equals("q")) {
                System.out.println("You quit the game.");
                playing = false;
            } else if (command.equals("u") ||
                    command.equals("d") ||
                    command.equals("l") ||
                    command.equals("r")) {
                int newRow = playerRow;
                int newCol = playerCol;
                if (command.equals("u")) {
                    newRow--;
                } else if (command.equals("d")) {
                    newRow++;
                } else if (command.equals("l")) {
                    newCol--;
                } else if (command.equals("r")) {
                    newCol++;
                }
                if (newRow < 0 || newRow >= maze.length ||
                        newCol < 0 || newCol >= maze[0].length) {
                    System.out.println("You cannot move outside the maze.");
                } else if (maze[newRow][newCol] == 1) {
                    System.out.println("You cannot move through a wall.");
                } else {
                    playerRow = newRow;
                    playerCol = newCol;
                    moves++;
                    if (maze[playerRow][playerCol] == 2) {
                        displayMaze(maze, playerRow, playerCol, moves);
                        System.out.println("Congratulations! You found the exit!");
                        System.out.println("Total moves: " + moves);
                        playing = false;
                    }
                }
            } else {
                System.out.println("Invalid command. Use U, D, L, R or Q.");
            }
        }
        input.close();
        System.out.println("Game over!");
    }
    public static void displayMaze(int[][] maze, int playerRow,
                                   int playerCol, int moves) {
        System.out.println();
        for (int row = 0; row < maze.length; row++) {
            for (int col = 0; col < maze[row].length; col++) {
                if (row == playerRow && col == playerCol) {
                    System.out.print("P ");
                } else if (maze[row][col] == 1) {
                    System.out.print("# ");
                } else if (maze[row][col] == 2) {
                    System.out.print("E ");
                } else {
                    System.out.print(". ");
                }
            }
            System.out.println();
        }
        System.out.println("Moves: " + moves);
        System.out.println();
    }
}