class Solution {
    public int[] twoSum(int[] nums, int target) {
        // TC: O(N) SC: O(N)
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            if (map.containsKey(target - nums[i])) {
                return new int[] {i, map.get(target - nums[i])};
            }
            map.put(nums[i], i);
        }
        return new int[] {-1, -1};
    }
}
        /*
        Brute TC: O(N^2) SC: O(1)
        for (int i = 0; i < nums.length; i++) {
            int sum = nums[i];
            for (int j = i + 1; j < nums.length; j++) {
                sum += nums[j];
                if (sum == target) return new int[] {i, j};
            }
        }
        return new int[] {-1, -1};
        */