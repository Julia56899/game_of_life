// Класс Grid представляет игровое поле — сетку клеток
public class Grid {

    // размер поля 20x20
    private static final int SIZE = 20;

    // двумерный массив: true = живая клетка, false = мёртвая
    private boolean[][] cells;

    // конструктор — создаёт пустое поле (все клетки мёртвые по умолчанию)
    public Grid() {
        cells = new boolean[SIZE][SIZE];
    }

    // задать состояние конкретной клетки вручную по координатам
    public void setCell(int row, int col, boolean alive) {
        cells[row][col] = alive;
    }

    // заполнить поле случайным образом — каждая клетка живёт с вероятностью 50%
    public void initRandom() {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                cells[i][j] = Math.random() > 0.5;
            }
        }
    }

    // посчитать количество живых соседей у клетки [row][col]
    // у каждой клетки до 8 соседей (по горизонтали, вертикали и диагонали)
    public int countNeighbors(int row, int col) {
        int count = 0;
        for (int i = -1; i <= 1; i++) {
            for (int j = -1; j <= 1; j++) {
                // пропускаем саму клетку
                if (i == 0 && j == 0) continue;

                // проверяем что сосед не выходит за границы поля
                if (row + i >= 0 && row + i < SIZE && col + j >= 0 && col + j < SIZE) {
                    if (cells[row + i][col + j]) {
                        count++;
                    }
                }
            }
        }
        return count;
    }

    // применить правила игры и вернуть новое поле следующего поколения
    // важно: не меняем текущее поле, создаём новое — иначе правила сломаются
    public Grid nextGeneration() {
        Grid newGrid = new Grid();
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                int neighbors = countNeighbors(i, j);

                if (cells[i][j]) {
                    // живая клетка: выживает если 2 или 3 соседа, иначе умирает
                    if (neighbors == 2 || neighbors == 3) {
                        newGrid.setCell(i, j, true);
                    } else {
                        newGrid.setCell(i, j, false);
                    }
                } else {
                    // мёртвая клетка: оживает если ровно 3 соседа
                    if (neighbors == 3) {
                        newGrid.setCell(i, j, true);
                    }
                }
            }
        }
        return newGrid;
    }

    // посчитать общее количество живых клеток на поле
    public int countAlive() {
        int aliveTotal = 0;
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                if (cells[i][j]) {
                    aliveTotal++;
                }
            }
        }
        return aliveTotal;
    }

    // напечатать поле в консоль: ■ = живая, □ = мёртвая
    public void print() {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                if (cells[i][j]) {
                    System.out.print("■");
                } else {
                    System.out.print("□");
                }
            }
            // перенос строки после каждой строки поля
            System.out.println();
        }
    }
}
