public class FindMinimum {
    public static void main(String[] args) {

        int[] nums = {120, 450, 200, 900, 350};

        int min = nums[0];

        for (int i = 1; i < nums.length; i++) {

            if (nums[i] < min) {
                min = nums[i];
            }
        }

        System.out.println("Minimum: " + min);
    }
}