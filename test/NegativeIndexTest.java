public class NegativeIndexTest {

    public static void main(String[] args) {
        ListOfLists<Integer> numbers = new ListOfLists<>();

        try {
            numbers.addToList(-1, 5);
            throw new AssertionError("Negative index should not be accepted.");
        } catch (IllegalArgumentException e) {
            System.out.println("Negative index test passed!");
        }
    }
}
