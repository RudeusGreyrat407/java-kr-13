import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

public class TaskBoard {
    private final Map<Integer, Task> tasks = new LinkedHashMap<>();

    public void add(Task x) {
        if (x == null) {
            throw new IllegalArgumentException("Задача не может быть null");
        }
        if (tasks.containsKey(x.getId())) {
            throw new IllegalArgumentException("Задача с id=" + x.getId() + " уже существует");
        }
        tasks.put(x.getId(), x);
    }

    public Optional<Task> findById(int id) {
        return Optional.ofNullable(tasks.get(id));
    }

    public boolean remove(int id) {
        return tasks.remove(id) != null;
    }

    public List<Task> getAll() {
        return new ArrayList<>(tasks.values());
    }

    public List<String> openTitlesFor(String assignee) {
        return tasks.values().stream()
                .filter(t -> !t.isDone() && Objects.equals(t.getAssignee(), assignee))
                .sorted(Comparator.comparingInt(Task::getPriority).reversed())
                .map(Task::getTitle)
                .toList();
    }

    public Map<String, List<Task>> groupByAssignee() {
        return tasks.values().stream()
                .collect(Collectors.groupingBy(Task::getAssignee));
    }
}