class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int left = 0;
        int right = numbers.length - 1;

        while(left < right) {
            int sum = numbers[left] + numbers[right];
            // System.out.println("left pointer" + left + "left ele" + numbers[left]);
            // System.out.println("right pointer" + right + "right ele" + numbers[right]);
            // System.out.println(sum);

            if (sum == target) {
                return new int[]{left+1, right+1};
            }
            if(sum < target) {
                left++;
            } else {
                right--;
            }
        }
        return new int[]{};
    }
}
