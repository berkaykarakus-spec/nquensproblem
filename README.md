<p align="center">
  <img src="assets/banner.svg" alt="N-Queens Visualizer Banner" width="100%"/>
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java"/>
  <img src="https://img.shields.io/badge/GUI-Java%20Swing-6366F1?style=for-the-badge" alt="Java Swing"/>
  <img src="https://img.shields.io/badge/Algorithm-Backtracking-10B981?style=for-the-badge" alt="Backtracking"/>
  <img src="https://img.shields.io/badge/Boards-4×4%20|%208×8%20|%2016×16-F59E0B?style=for-the-badge" alt="Board Sizes"/>
</p>

An interactive **N-Queens problem solver** built with pure **Java & Java Swing**. Instead of just printing a final board, it records every single decision the backtracking algorithm makes so you can step forward, rewind, or watch it think live.

---

## ✨ Visual Preview

<p align="center">
  <img src="assets/board-preview.svg" alt="N-Queens Board Preview" width="92%"/>
</p>

---

## 🚀 Key Features

- **Two Entry Points:** Run `NQueensVisualizer` for the interactive Swing GUI or `Main` for a quick console dump across `4×4`, `8×8`, and `16×16`.
- **Full Step History (`List<Step>`):** Snapshots the board state on every `TRY`, `PLACE`, `REJECT`, `BACKTRACK`, and `SOLUTION` event.
- **Color-Coded Board:** Instantly see threatened squares, active attempts, placed queens (`♛`), and dead-end rollbacks.
- **Live Controls & Stats:** `Previous`, `Next`, `Auto Play` / `Pause` (`100 ms` Swing `Timer`), `Reset`, plus live queen coordinates and step counters.

---

## 🧠 How the Algorithm Works

```mermaid
flowchart LR
    A["Start at row 0"] --> B["TRY (row, col)"]
    B --> C{"isSafe(row, col)?"}
    C -- No --> D["REJECT & next col"]
    C -- Yes --> E["PLACE queen"]
    E --> F{"row + 1 == N?"}
    F -- Yes --> G["SOLUTION ✓"]
    F -- No --> H["Recurse solve(row + 1)"]
    H -- Dead end --> I["BACKTRACK (remove queen)"]
    I --> D
```

### Inside the Code

<table>
  <tr>
    <td width="50%" align="center">
      <b>Recursive Backtracking Engine</b><br/>
      <img src="assets/code-backtracking.svg" alt="NQueens.java solve method" width="100%"/>
    </td>
    <td width="50%" align="center">
      <b>Column &amp; Diagonal Constraint Check</b><br/>
      <img src="assets/code-safety.svg" alt="NQueens.java isSafe method" width="100%"/>
    </td>
  </tr>
</table>

---

## 📂 Project Structure

| File | Role |
| :--- | :--- |
| `src/NQueens.java` | Core solver (`isSafe`, `solve`, `saveStep`) storing immutable board snapshots. |
| `src/Step.java` | Data model holding `boardState`, `action`, `row`, `col`, and status `message`. |
| `src/NQueensVisualizer.java` | Java Swing desktop UI with legend, stats sidebar, queen list, and playback timer. |
| `src/Main.java` | Console runner that solves and prints `4×4`, `8×8`, and `16×16` boards with step counts. |

---

## 🛠️ Run It Locally

```bash
# Compile all sources
javac src/*.java

# Launch the interactive Java Swing Visualizer
java -cp src NQueensVisualizer

# Or run the console version (4×4, 8×8, 16×16)
java -cp src Main
```

> **Tip:** Start with **4×4** in Auto Play to see backtracking in seconds, then switch to **8×8** or **16×16** to watch the search tree grow!
