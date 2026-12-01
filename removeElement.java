import java.util.Arrays;

public class removeElement {
    public static void main(String[] args) {
        int[]  nums = {3, 2, 2, 3};

        Solution sc = new Solution();
        int k = sc.removeElement(nums, 2);
        System.out.println("Unique count" + k);
        System.out.println("Array: "+ Arrays.toString(Arrays.copyOf(nums, k)));
    }
}

class Solution {
    public int removeElement(int[] nums, int val) {
        int k = 0;
        for (int i = 0; i < nums.length; i++) {
            if(nums[i] != val){
                 nums[k] = nums[i];
                k++;
            }
        }
        return k;
    }
}
