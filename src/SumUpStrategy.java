import java.util.*;

public class SumUpStrategy implements ListOfLists.ListAggregationStrategy<Integer, Integer> {

    @Override
    public Integer aggregateList(List<Integer> data) {
        
        int sum = 0;
        for (int num : data) {
            sum += num;
        }
        return sum;
    }
}
