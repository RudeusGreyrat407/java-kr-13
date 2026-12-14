import java.util.List;

public class Main {
    public static void main(String[] args) {
        TaskBoard board = new TaskBoard();

        Task t1 = new Task(1, "Настроить БД", "Алексей", 4, false);
        Task t2 = new Task(2, "Починить авторизацию", "Алексей", 5, false);
        Task t3 = new Task(3, "Написать тесты", "Алексей", 3, true);
        Task t4 = new Task(4, "Сверстать главную", "Мария", 2, false);
        Task t5 = new Task(5, "Обновить документацию", "Мария", 5, false);
        Task t6 = new Task(6, "Провести ревью", "Дмитрий", 1, true);

        board.add(t1);
        board.add(t2);
        board.add(t3);
        board.add(t4);
        board.add(t5);
        board.add(t6);

        System.out.println("Все задачи:");
        List<Task> allTasks = board.getAll();
        allTasks.forEach(System.out::println);

        allTasks.clear();
        System.out.println("\nЗадач в доске после очистки копии списка: " + board.getAll().size());

        System.out.println("\nПоиск id=2: " + board.findById(2));
        System.out.println("Поиск id=99: " + board.findById(99));

        System.out.println("\nОткрытые задачи Алексея: " + board.openTitlesFor("Алексей"));
        System.out.println("Открытые задачи Марии: " + board.openTitlesFor("Мария"));

        System.out.println("\nГруппировка по исполнителям:");
        board.groupByAssignee().forEach((assignee, list) ->
                System.out.println(assignee + " -> " + list)
        );

        System.out.println("\nУдаление id=6: " + board.remove(6));
        System.out.println("Повторное удаление id=6: " + board.remove(6));

        try {
            new Task(0, "", "Иван", 10, false);
        } catch (IllegalArgumentException e) {
            System.out.println("\nОшибка конструктора перехвачена: " + e.getMessage());
        }

        try {
            board.add(new Task(1, "Дубликат задачи", "Олег", 3, false));
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка дубликата перехвачена: " + e.getMessage());
        }
    }
}