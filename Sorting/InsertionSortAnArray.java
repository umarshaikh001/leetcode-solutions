public class InsertionSortAnArray {

    static int[] insertionSort(int[] nums) {

        int n = nums.length;

        for(int i = 1; i < n; i++) {

            int current = nums[i];
            int previous = i - 1;

            while(previous >= 0 && nums[previous] > current) {

                nums[previous + 1] = nums[previous];
                previous--;
            }

            nums[previous + 1] = current;
        }

        return nums;
    }

    public static void main(String[] args) {

        int[] nums = {5, 3, 8, 2, 1, 4};

        int[] result = insertionSort(nums);

        for(int i : result) {
            System.out.print(i + " ");
        }
    }
}
