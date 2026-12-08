
public class Step {

    private int[][] boardState;

    private String action;

    private int row;
    private int col;

    private String message;

    public Step(int[][] boardState, String action,
                int row, int col, String message) {

        this.boardState = boardState;
        this.action = action;
        this.row = row;
        this.col = col;
        this.message = message;
    }

    public int[][] getBoardState() {
        return boardState;
    }

    public String getAction() {
        return action;
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    public String getMessage() {
        return message;
    }
}
