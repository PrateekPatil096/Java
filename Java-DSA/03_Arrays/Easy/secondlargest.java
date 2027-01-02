public class secondlargest {

    public static int secondLargestElement(int[] nums) {
        if (nums == null || nums.length < 2) {
            return -1;
        }

        int max1 = Integer.MIN_VALUE;
        int max2 = Integer.MIN_VALUE;

        for (int num : nums) {
            if (num > max1) {
                max2 = max1;
                max1 = num;
            } else if (num < max1 && num > max2) {
                max2 = num;
            }
        }

        return max2 == Integer.MIN_VALUE ? -1 : max2;
    }

    public static void main(String[] args) {
        int[] nums = {8, 8, 7, 6, 5};
        System.out.println(secondLargestElement(nums)); // 7
    }
}