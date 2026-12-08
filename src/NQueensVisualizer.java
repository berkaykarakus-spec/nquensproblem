
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.List;

public class NQueensVisualizer extends JFrame {

    private final JComboBox<Integer> sizeBox =
            new JComboBox<>(new Integer[]{4, 8, 16});

    private final JPanel boardPanel = new JPanel();
    private final JPanel positionsPanel = new JPanel();
    private final JLabel rowLabel = new JLabel("Current Row: -");
    private final JLabel queensLabel = new JLabel("Queens Placed: 0");
    private final JLabel triedLabel = new JLabel("Positions Tried: 0");
    private final JLabel statusLabel = new JLabel("Ready");

    private final JButton previousButton = new JButton("Previous");
    private final JButton nextButton = new JButton("Next");
    private final JButton playButton = new JButton("Auto Play");
    private final JButton resetButton = new JButton("Reset");

    private NQueens solver;
    private List<Step> steps;
    private int currentStep = 0;
    private int boardSize = 4;

    private Timer timer;

    private final int playbackStride = 1;

    private final Color LIGHT = new Color(219, 232, 213);
    private final Color DARK = new Color(29, 24, 40);
    private final Color YELLOW = new Color(255, 220, 70);
    private final Color RED = new Color(255, 0, 0);
    private final Color GREEN = new Color(50, 255, 50);
    private final Color BLUE = new Color(45, 45, 255);

    public NQueensVisualizer() {
        setTitle("N-Queens Visualizer");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(950, 680);
        setLocationRelativeTo(null);

        createInterface();
        loadBoard(4);

        setVisible(true);
    }

    private void createInterface() {

        setLayout(new BorderLayout(10, 10));

        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JLabel title = new JLabel("N-Queens Visualizer");
        title.setFont(new Font("Times New Roman", Font.BOLD, 25));

        topPanel.add(title);
        topPanel.add(new JLabel("Board Size:"));
        topPanel.add(sizeBox);

        add(topPanel, BorderLayout.NORTH);

        JPanel leftPanel = new JPanel();
        leftPanel.setPreferredSize(new Dimension(190, 0));
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));
        leftPanel.setBorder(new EmptyBorder(15, 10, 15, 10));

        JLabel legendTitle = new JLabel("Legend");
        legendTitle.setFont(new Font("Times New Roman", Font.BOLD, 18));

        leftPanel.add(legendTitle);
        leftPanel.add(Box.createVerticalStrut(15));

        addLegend(leftPanel, YELLOW, "Trying position");
        addLegend(leftPanel, RED, "Threatened / Rejected");
        addLegend(leftPanel, GREEN, "Queen placed");
        addLegend(leftPanel, BLUE, "Backtracking");

        leftPanel.add(Box.createVerticalStrut(25));

        JLabel positionsTitle = new JLabel("Queen Positions");
        positionsTitle.setFont(new Font("Times New Roman", Font.BOLD, 17));
        leftPanel.add(positionsTitle);

        positionsPanel.setLayout(new BoxLayout(positionsPanel, BoxLayout.Y_AXIS));
        leftPanel.add(positionsPanel);

        add(leftPanel, BorderLayout.WEST);

        boardPanel.setPreferredSize(new Dimension(520, 520));
        boardPanel.setBackground(Color.WHITE);

        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.add(boardPanel);

        add(centerPanel, BorderLayout.CENTER);

        JPanel rightPanel = new JPanel();
        rightPanel.setPreferredSize(new Dimension(190, 0));
        rightPanel.setLayout(new BoxLayout(rightPanel, BoxLayout.Y_AXIS));
        rightPanel.setBorder(new EmptyBorder(25, 10, 10, 10));

        JLabel statsTitle = new JLabel("Statistics");
        statsTitle.setFont(new Font("Times New Roman", Font.BOLD, 18));

        rightPanel.add(statsTitle);
        rightPanel.add(Box.createVerticalStrut(25));
        rightPanel.add(rowLabel);
        rightPanel.add(Box.createVerticalStrut(15));
        rightPanel.add(queensLabel);
        rightPanel.add(Box.createVerticalStrut(15));
        rightPanel.add(triedLabel);

        add(rightPanel, BorderLayout.EAST);

        JPanel bottomPanel = new JPanel(new FlowLayout());

        bottomPanel.add(previousButton);
        bottomPanel.add(nextButton);
        bottomPanel.add(playButton);
        bottomPanel.add(resetButton);

        bottomPanel.add(statusLabel);

        add(bottomPanel, BorderLayout.SOUTH);

        sizeBox.addActionListener(e -> {
            Integer selected = (Integer) sizeBox.getSelectedItem();
            if (selected != null) {
                stopTimer();
                loadBoard(selected);
            }
        });

        previousButton.addActionListener(e -> previousStep());
        nextButton.addActionListener(e -> nextStep());
        playButton.addActionListener(e -> togglePlay());
        resetButton.addActionListener(e -> reset());

    }

    private void addLegend(JPanel panel, Color color, String text) {

        JPanel item = new JPanel(new FlowLayout(FlowLayout.LEFT));

        JLabel square = new JLabel("   ");
        square.setOpaque(true);
        square.setBackground(color);
        square.setPreferredSize(new Dimension(22, 22));

        item.add(square);
        item.add(new JLabel(text));

        panel.add(item);
    }

    private void loadBoard(int size) {

            boardSize = size;
            currentStep = 0;

            solver = new NQueens(boardSize);
            solver.solveNQueens();

            steps = solver.getSteps();

            drawStep();

    }

    private void drawStep() {

        if (steps == null || steps.isEmpty()) {
            return;
        }

        Step step = steps.get(currentStep);
        int[][] board = step.getBoardState();

        boardPanel.removeAll();
        boardPanel.setLayout(new GridLayout(boardSize, boardSize));

        int cellSize = Math.max(25, 520 / boardSize);

        for (int row = 0; row < boardSize; row++) {
            for (int col = 0; col < boardSize; col++) {

                JLabel square = new JLabel("", SwingConstants.CENTER);
                square.setOpaque(true);
                square.setFont(new Font("Serif", Font.BOLD,
                        Math.max(16, cellSize / 2)));

                Color color = (row + col) % 2 == 0 ? LIGHT : DARK;

                if (isThreatened(board, row, col)) {
                    color = RED;
                }

                if (board[row][col] == 1) {
                    color = GREEN;
                    square.setText("♛");
                }

                if (row == step.getRow() && col == step.getCol()) {

                    if (step.getAction().equals("TRY")) {
                        color = YELLOW;
                    } else if (step.getAction().equals("REJECT")) {
                        color = RED;
                    } else if (step.getAction().equals("BACKTRACK")) {
                        color = BLUE;
                    } else if (step.getAction().equals("PLACE")) {
                        color = GREEN;
                        square.setText("♛");
                    }
                }

                square.setBackground(color);
                square.setBorder(BorderFactory.createLineBorder(Color.GRAY));
                boardPanel.add(square);
            }
        }

        boardPanel.revalidate();
        boardPanel.repaint();

        updateInformation(step, board);
    }

    private boolean isThreatened(int[][] board, int row, int col) {

        if (board[row][col] == 1) {
            return false;
        }

        for (int r = 0; r < boardSize; r++) {
            for (int c = 0; c < boardSize; c++) {

                if (board[r][c] == 1) {

                    if (r == row || c == col ||
                            Math.abs(r - row) == Math.abs(c - col)) {
                        return true;
                    }
                }
            }
        }

        return false;
    }

    private void updateInformation(Step step, int[][] board) {

        int queenCount = 0;

        positionsPanel.removeAll();

        for (int row = 0; row < boardSize; row++) {
            for (int col = 0; col < boardSize; col++) {

                if (board[row][col] == 1) {
                    queenCount++;

                    JLabel position = new JLabel(
                            "Queen: (" + (row + 1) + ", " + (col + 1) + ")"
                    );

                    positionsPanel.add(position);
                }
            }
        }

        rowLabel.setText("Current Row: " +
                (step.getRow() >= 0 ? step.getRow() + 1 : "-"));

        queensLabel.setText("Queens Placed: " + queenCount);
        triedLabel.setText("Positions Tried: " + (currentStep + 1));

        statusLabel.setText(step.getMessage());

        positionsPanel.revalidate();
        positionsPanel.repaint();

        previousButton.setEnabled(currentStep > 0);
        nextButton.setEnabled(currentStep < steps.size() - 1);
    }

    private void nextStep() {

        if (currentStep < steps.size() - 1) {
            currentStep = Math.min(
                    currentStep + playbackStride,
                    steps.size() - 1
            );

            drawStep();
        }
    }

    private void previousStep() {

        if (currentStep > 0) {
            currentStep = Math.max(0, currentStep - playbackStride);
            drawStep();
        }
    }

    private void togglePlay() {

        if (timer != null && timer.isRunning()) {
            stopTimer();
            playButton.setText("Auto Play");
            return;
        }

        if (currentStep >= steps.size() - 1) {
            currentStep = 0;
            drawStep();
        }

        playButton.setText("Pause");

        timer = new Timer(100, e -> {

            if (currentStep >= steps.size() - 1) {
                stopTimer();
                playButton.setText("Auto Play");
                return;
            }

            nextStep();
        });

        timer.start();
    }

    private void stopTimer() {

        if (timer != null) {
            timer.stop();
            timer = null;
        }

        playButton.setText("Auto Play");
    }

    private void reset() {

        stopTimer();
        currentStep = 0;
        drawStep();
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(NQueensVisualizer::new);
    }
}
