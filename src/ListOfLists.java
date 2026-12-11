import java.util.*;

public class ListOfLists<T> implements Iterable<T> {

    interface ListAggregationStrategy<E, R> {
        R aggregateList(List<E> input);
    }

    private List<List<T>> content = new ArrayList<>();

    public void addToList(int listNumber, T element) {

        if (listNumber < 0) {
            throw new IllegalArgumentException(
                "List number cannot be negative: " + listNumber
            );
        }

        // Leere Listen auffüllen bis listNumber gültig wird
        while (content.size() <= listNumber) {
            content.add(new ArrayList<>());
        }

        content.get(listNumber).add(element);

    }

    @Override
    public Iterator<T> iterator() {
        return new FlatIterator();
    }

    public <R> List<R> aggregateAll(ListAggregationStrategy<T, R> strategy) {
        
        List<R> results = new ArrayList<>(); 
        for (List<T> sublist : content) {
            results.add(strategy.aggregateList(sublist));
        }
        return results;
    }

    class FlatIterator implements Iterator<T> {

        private int outerIndex = 0;
        private int innerIndex = 0;

        @Override
        public boolean hasNext(){

            while (outerIndex < content.size()) {
                if (innerIndex < content.get(outerIndex).size()) {
                    return true;
                }
                else {
                    outerIndex++;
                    innerIndex = 0;
                }
            }
            return false;
        }

        @Override
        public T next(){

            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            return content.get(outerIndex).get(innerIndex++);
        }
    }
}