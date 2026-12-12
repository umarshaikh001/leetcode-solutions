
public class LC852_PeakIndexInMountainArray {

    static int peakIndex(int[] nums) {

        int n = nums.length;
        int s = 0;
        int e = n - 1;
        int peak = -1;

        while (s <= e) {

            int mid = (s + e) / 2;

            if (mid + 1 < n && nums[mid] < nums[mid + 1]) {

                s = mid + 1;

            } else {

                peak = mid;
                e = mid - 1;
            }
        }

        return peak;
    }

    public static void main(String[] args) {

        int[] nums = {1, 2, 3, 4, 5, 4, 3};

        System.out.println(peakIndex(nums));
    }
}
