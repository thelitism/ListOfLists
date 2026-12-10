import java.util.*;

public class StrategyTest {

    public static void main(String[] args) {

        ConcatStrategy concat = new ConcatStrategy();

        check(
            concat.aggregateList(Arrays.asList("Hello", "World"))
                .equals("Hello-World"),
            "String concatenation failed."
        );

        check(
            concat.aggregateList(Collections.emptyList()).equals(""),
            "Empty string list should return an empty string."
        );

        SumUpStrategy sum = new SumUpStrategy();

        check(
            sum.aggregateList(Arrays.asList(10, 20, 30)) == 60,
            "Integer sum failed."
        );

        check(
            sum.aggregateList(Collections.emptyList()) == 0,
            "Empty integer list should return zero."
        );

        System.out.println("All strategy tests passed!");
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
