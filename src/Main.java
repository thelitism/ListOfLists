import java.util.List;

public class Main {
    public static void main(String[] args) {

        // Example 1: Flattening nested lists
        ListOfLists<String> names = new ListOfLists<>();

        names.addToList(0, "John");
        names.addToList(0, "Eve");
        names.addToList(1, "Bob");

        System.out.println("All names:");
        for (String name : names) {
            System.out.println(name);
        }

        // Example 2: String aggregation
        List<String> concatenated =
                names.aggregateAll(new ConcatStrategy());

        System.out.println("\nConcatenated lists:");
        System.out.println(concatenated);

        // Example 3: Integer aggregation
        ListOfLists<Integer> numbers = new ListOfLists<>();

        numbers.addToList(0, 10);
        numbers.addToList(0, 20);
        numbers.addToList(1, 5);
        numbers.addToList(1, 15);

        List<Integer> sums =
                numbers.aggregateAll(new SumUpStrategy());

        System.out.println("\nSum of each list:");
        System.out.println(sums);
    }
}
