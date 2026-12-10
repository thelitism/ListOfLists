import java.util.*;

public class ConcatStrategy implements ListOfLists.ListAggregationStrategy<String, String> {

    @Override
    public String aggregateList(List<String> data) {

        if (data.isEmpty()) {
            return "";
        }

        String result = "";
        for (String str : data) {

            if (result.length() > 0) {
                result += "-";
            }
            result += str;
        }
        return result;
    }
}
