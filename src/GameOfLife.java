// Класс GameOfLife управляет логикой игры: запускает эволюцию и задаёт конфигурации
public class GameOfLife {

    // игровое поле
    Grid grid;

    // конструктор — принимает готовое поле снаружи
    public GameOfLife(Grid grid) {
        this.grid = grid;
    }

    // запустить игру на заданное количество шагов
    public void run(int steps) {
        System.out.println("Начальное состояние:");
        grid.print();
        System.out.println("Живых клеток: " + grid.countAlive());
        System.out.println();

        for (int i = 1; i <= steps; i++) {
            // вычисляем следующее поколение
            grid = grid.nextGeneration();
            System.out.println("--- Шаг " + i + " ---");
            grid.print();
            System.out.println("Живых клеток: " + grid.countAlive());
            System.out.println();
        }
    }

    // конфигурация Блинкер — три клетки в ряд, пульсирует каждый шаг
    public void initBlinker() {
        grid.setCell(10, 9, true);
        grid.setCell(10, 10, true);
        grid.setCell(10, 11, true);
    }

    // конфигурация Планер — фигура из 5 клеток, ползёт по полю
    public void initGlider() {
        grid.setCell(1, 2, true);
        grid.setCell(2, 3, true);
        grid.setCell(3, 1, true);
        grid.setCell(3, 2, true);
        grid.setCell(3, 3, true);
    }
}
