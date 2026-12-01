import java.util.Arrays;

public class removeDuplicateArray {
    public static void main(String[] args) {
        int[]  nums = {1, 2, 2, 2, 3};

        Solution sc = new Solution();
        int k = sc.removeDuplicates(nums);
        System.out.println("Unique count" + k);
        System.out.println("Array: "+ Arrays.toString(Arrays.copyOf(nums, k)));
    }
}

class Solution {
    public int removeDuplicates(int[] nums) {
        int k= 1;
        for (int i = 1; i < nums.length; i++) {
            if(nums[i] != nums[i-1]){
                nums[k] = nums[i];
                k++;
            }
        }
        return k;
    }
}
