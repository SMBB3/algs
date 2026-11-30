import java.util.*;

public class task2 {
    public static class TwoSum {
        public static int[] twoSum(int[] nums, int target) {
            Map<Integer, Integer> seen = new HashMap<>();
            for (int i = 0; i < nums.length; i++) {
                int complement = target - nums[i];

                if (seen.containsKey(complement)) {
                    return new int[]{seen.get(complement), i};
                }

                seen.put(nums[i], i);
            }

            return new int[]{};
        }

        public static void main(String[] args) {
            // Тест 1
            int[] nums1 = {2, 7, 11, 15};
            int target1 = 9;
            System.out.println(Arrays.toString(twoSum(nums1, target1)));

            // Тест 2
            int[] nums2 = {3, 2, 4};
            int target2 = 6;
            System.out.println(Arrays.toString(twoSum(nums2, target2)));

            // Тест 3
            int[] nums3 = {3, 3};
            int target3 = 6;
            System.out.println(Arrays.toString(twoSum(nums3, target3)));
        }
    }
}
