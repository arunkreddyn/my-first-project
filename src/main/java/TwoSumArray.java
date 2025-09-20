import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/*
 * This class provides a method to find two indices in an array such that the numbers at those indices add up to a specific target.
 * It uses a HashMap to store the numbers and their indices for efficient lookup.
 */
public class TwoSumArray {

    public static void main(String[] args) {
        TwoSumArray solution = new TwoSumArray();
        int[] nums = {2, 7, 11, 15};
        int target = 9;
        int[] result = solution.twoSum(nums, target);
        System.out.println("Indices: [" + result[0] + ", " + result[1] + "]");
        int[] resultUsingSet = solution.twoSum2(nums, target);
        System.out.println("Numbers: " + resultUsingSet[0] + ", " + resultUsingSet[1]);
    }

    // Time Complexity: O(n) - We traverse the list containing n elements only once. Each lookup in the hash map costs O(1) time.
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int diff = target - nums[i];
            if (map.containsKey(diff)) {
                return new int[]{map.get(diff), i};
            }
            map.put(nums[i], i);
        }
        throw new IllegalArgumentException("No two sum solution");
    }
    //return an array of integers and return it directly.
    //throw new IllegalArgumentException("No two sum solution"); to indicate that no valid pair was found.
    public int[] twoSum2(int[] nums, int target) {
        Set<Integer> set = new HashSet<>();
        for(int num:nums){
            int diff=target-num;
            if(set.contains(diff)){
                return new int[]{diff,num};
            }
            set.add(num);
        }
        throw new IllegalArgumentException("No two sum solution");
    }
}

