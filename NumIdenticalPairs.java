import java.util.HashMap;
import java.util.Map;

public class NumIdenticalPairs {
    public int numIdenticalPairs(int[] nums) {
        Map<Integer, Integer> counts = new HashMap<>();
        int goodPairs = 0;
        
        for (int num : nums) {
            int count = counts.getOrDefault(num, 0);
            goodPairs += count;
            counts.put(num, count + 1);
        }
        return goodPairs;
    }
}