
class Solution {

    // Find first position of target
    static int lower(int[] nums, int target) {

        int n = nums.length;
        int s = 0;
        int e = n - 1;

        while (s <= e) {

            int mid = s + (e - s) / 2;

            if (nums[mid] < target) {
                s = mid + 1;
            }
            else {
                e = mid - 1;
            }
        }

        return s;
    }

    // Find position after the last occurrence
    static int upper(int[] nums, int target) {

        int n = nums.length;
        int s = 0;
        int e = n - 1;

        while (s <= e) {

            int mid = s + (e - s) / 2;

            if (nums[mid] <= target) {
                s = mid + 1;
            }
            else {
                e = mid - 1;
            }
        }

        return s;
    }

    public int[] searchRange(int[] nums, int target) {

        int lb = lower(nums, target);

        if (lb == nums.length || nums[lb] != target) {
            return new int[] {-1, -1};
        }

        int ub = upper(nums, target);

        return new int[] {lb, ub - 1};
    }
}
