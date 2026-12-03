import java.util.HashMap;
import java.util.Map;

class CountbadPairs {
    public long countBadPairs(int[] nums) {
        Map<Integer, Integer> seenOffsets = new HashMap<>();
        long badPairs = 0;
        for (int pos = 0; pos < nums.length; pos++) {
            int offset = nums[pos] - pos;
            int sameOffset = seenOffsets.getOrDefault(offset, 0);
            badPairs += pos - sameOffset;
            seenOffsets.put(offset, sameOffset + 1);
        }

        return badPairs;
    }
}