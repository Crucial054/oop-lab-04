import java.util.List;
import java.util.NoSuchElementException;

public class Main {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(1, 2, 2, 3, 4);
        List<String> words = List.of("super", "group", "team");

        System.out.println("Числа: " + numbers);
        System.out.println("Среднее значение: " + StreamMethods.avg(numbers));

        System.out.println("Строки: " + words);
        System.out.println("Верхний регистр с префиксом: "
                + StreamMethods.decorateWithPrefix(words));

        System.out.println("Квадраты чисел, встречающихся один раз: "
                + StreamMethods.uniqueSquares(numbers));

        System.out.println("Последний элемент: " + StreamMethods.tail(words));
        try {
            StreamMethods.tail(List.of());
        } catch (NoSuchElementException e) {
            System.out.println("Пустая коллекция, это исключение: " + e.getMessage());
        }

        System.out.println("Сумма чётных чисел: "
                + StreamMethods.sumOfEven(new int[]{1, 2, 3, 4, 5, 6}));
        System.out.println("Отсутствуют чётные числа: "
                + StreamMethods.sumOfEven(new int[]{1, 3, 5}));

        System.out.println("Map из строк: " + StreamMethods.splitByFirstChar(words));
    }
}