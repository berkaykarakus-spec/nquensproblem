public  class Main {
public static void main(String[] args) {

    int[] sizes = {4, 8, 16};

    for (int size : sizes) {

        NQueens queens = new NQueens(size);

        boolean result = queens.solveNQueens();

        System.out.println("\nBoard size: " + size + "x" + size);

        if (result) {

            System.out.println("Solution found!");

            for (int i = 0; i < size; i++) {
                for (int j = 0; j < size; j++) {

                    if (queens.getBoard()[i][j] == 1) {
                        System.out.print("♛ ");
                    } else {
                        System.out.print(". ");
                    }
                }

                System.out.println();
            }

            System.out.println(
                    "Total recorded steps: " +
                            queens.getSteps().size()
            );
        }
        else {
            System.out.println("No solution found.");
        }
    }
}
}