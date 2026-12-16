class Main {
    public static void main(String[] args) {

        int[] nums = {120, 450, 200, 900, 350};

        int max = nums[0];

        for (int i = 1; i < nums.length; i++) {

            if (nums[i] > max) {
                max = nums[i];
            }
        }

        System.out.println("Maximum: " + max);
    }
}