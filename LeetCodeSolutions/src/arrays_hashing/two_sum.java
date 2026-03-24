package arrays_hashing;

import java.util.HashMap;
import java.util.Map;

public class two_sum {
    public int[] twoSum(int[] nums, int target) {

        Map<Integer, Integer> seen = new HashMap<>();

        for(int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];

            if(seen.containsKey(complement))
                return new int[] {i, seen.get(complement)};

            seen.put(nums[i], i);
        }
        return new int[] {};
    }
}

// Imagine a party where you need two people whose ages add up to 30.
// Brute force: check every pair of people → slow O(n²)
// Better: carry a notepad. For each person, check if their complement is already written down.

// Meet Alice age 12 → need 18 → notepad empty → write down {12: Alice}
// Meet Bob age 22   → need 8  → not on notepad → write down {22: Bob}
// Meet Carol age 18 → need 12 → Alice is 12! → done, return both

// The notepad is the HashMap. The whole trick is:
// instead of looking for a pair, ask "have I already seen the number I need?"