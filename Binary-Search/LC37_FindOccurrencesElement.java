public class LC37_FindOccurrencesElement {

    static int lowerBound(int[] nums, int target) {

        int n = nums.length;
        int s = 0;
        int e = n - 1;

        while (s <= e) {

            int mid = (s + e) / 2;

            if (nums[mid] < target) {
                s = mid + 1;
            }
            else {
                e = mid - 1;
            }
        }

        return s;
    }

    static int upperBound(int[] nums, int target) {

        int n = nums.length;
        int s = 0;
        int e = n - 1;

        while (s <= e) {

            int mid = (s + e) / 2;

            if (nums[mid] <= target) {
                s = mid + 1;
            }
            else {
                e = mid - 1;
            }
        }

        return s;
    }

    public static void main(String[] args) {

        int[] nums = {10, 20, 20, 20, 30, 40};

        int target = 20;

        int lb = lowerBound(nums, target);
        int ub = upperBound(nums, target);

        int ans = ub - lb;

        System.out.println(ans);
    }
}

    

