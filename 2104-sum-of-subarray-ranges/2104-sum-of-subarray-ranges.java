
class Solution {
    public long subArrayRanges(int[] nums) {
        return sumSubarrayExtremes(nums, true) - sumSubarrayExtremes(nums, false);
    }

    private long sumSubarrayExtremes(int[] nums, boolean findMax) {
        int n = nums.length;
        long total = 0;
        Deque<Integer> stack = new ArrayDeque<>();

        for (int right = 0; right <= n; right++) {
            while (!stack.isEmpty() && (right == n || 
                  (findMax ? nums[stack.peek()] <= nums[right] : nums[stack.peek()] >= nums[right]))) {
                int mid = stack.pop();
                int left = stack.isEmpty() ? -1 : stack.peek();
                long count = (long) (mid - left) * (right - mid);
                total += count * nums[mid];
            }
            stack.push(right);
        }

        return total;
    }
}