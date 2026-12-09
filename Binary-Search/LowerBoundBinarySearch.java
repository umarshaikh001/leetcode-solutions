
public class LowerBoundBinarySearch {

    static int lowerBound(int[] nums, int target) {

        int n = nums.length;
        int s = 0;
        int e = n - 1;

        while(s <= e) {

            int mid = (s + e) / 2;

            if(nums[mid] < target) {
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

        int ans = lowerBound(nums, 20);

        System.out.println(ans);
    }
}
