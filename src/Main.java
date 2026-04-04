// Точка входа в программу — запускает три конфигурации игры
public class Main {
    public static void main(String[] args) {

        // --- Конфигурация 1: случайное поле ---
        System.out.println("=============================");
        System.out.println("       СЛУЧАЙНАЯ             ");
        System.out.println("=============================");
        Grid grid1 = new Grid();
        GameOfLife game1 = new GameOfLife(grid1);
        grid1.initRandom();
        game1.run(10);

        // --- Конфигурация 2: Блинкер ---
        // три клетки в ряд — пульсирует между горизонталью и вертикалью
        System.out.println("=============================");
        System.out.println("         БЛИНКЕР             ");
        System.out.println("=============================");
        Grid grid2 = new Grid();
        GameOfLife game2 = new GameOfLife(grid2);
        game2.initBlinker();
        game2.run(10);

        // --- Конфигурация 3: Планер ---
        // фигура из 5 клеток которая ползёт по полю
        System.out.println("=============================");
        System.out.println("          ПЛАНЕР             ");
        System.out.println("=============================");
        Grid grid3 = new Grid();
        GameOfLife game3 = new GameOfLife(grid3);
        game3.initGlider();
        game3.run(10);
    }
}
