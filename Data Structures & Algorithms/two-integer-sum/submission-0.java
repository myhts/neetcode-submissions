class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> store = new HashMap<>();

        for(int i=0; i < nums.length; i++) {
            int seen = target - nums[i];
            if (store.containsKey(seen)) {
                return new int[]{store.get(seen), i};
            } else {
                store.put(nums[i], i);
            }
        }
        return new int[]{};
    }
}
