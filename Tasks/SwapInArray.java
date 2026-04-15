
public class SwapInArray {

    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 4, 5};

        int start = 0;
        int end = nums.length - 1;

        while (start < end) {
            int temp = nums[start];
            nums[start] = nums[end];
            nums[end] = temp;
            start++;
            end--;
        }

        for (int i = 0; i < nums.length; i++) {
            System.out.println(nums[i]);
        }

        // for (int start = 0; start < nums.length; start++) {
        //         int temp = nums[start];
        //         nums[start] = nums[end];
        //         nums[end] = temp;
        //         end--;
        // }
        // for (int i = 0; i < nums.length; i++) {
        //     System.out.println(nums[i]);
        // }
    }
}
