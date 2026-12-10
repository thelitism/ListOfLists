import java.util.*;

public class ListOfListsTest {

    public static void main(String[] args) {
        ListOfLists<Integer> numbers = new ListOfLists<>();

        numbers.addToList(0, 1);
        numbers.addToList(0, 2);
        numbers.addToList(2, 3);

        List<Integer> flattened = new ArrayList<>();
        for (int number : numbers) {
            flattened.add(number);
        }

        check(flattened.equals(Arrays.asList(1, 2, 3)),
              "Iterator should flatten nested lists.");

        List<Integer> sums = numbers.aggregateAll(
            list -> list.stream().mapToInt(Integer::intValue).sum()
        );

        check(sums.equals(Arrays.asList(3, 0, 3)),
              "Aggregation should include empty lists.");

        Iterator<Integer> iterator = numbers.iterator();
        while (iterator.hasNext()) {
            iterator.next();
        }

        boolean exceptionThrown = false;
        try {
            iterator.next();
        } catch (NoSuchElementException e) {
            exceptionThrown = true;
        }

        check(exceptionThrown,
              "next() should throw NoSuchElementException at the end.");

        System.out.println("All tests passed!");
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
