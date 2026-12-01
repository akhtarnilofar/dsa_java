import java.util.List;
import java.util.ArrayList;
public class extraCandiesArray {
    public static void main(String[] args) {
        int[] candies = {2,3,5,1,3};
        int extraCandies = 3;

        Solution sc = new Solution();
        List<Boolean> ls = sc.kidsWithCandies(candies, extraCandies);
        System.out.println(ls);
        
    }
}

class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        List<Boolean> result = new ArrayList<>();
        int max = 0;
        // Step 1: Find maximum
        for (int i = 0; i < candies.length; i++) {
            if (candies[i] > max) {
                max = candies[i];
            }
        }
        // Step 2: Check each child
        for (int i = 0; i < candies.length; i++) {
            if (candies[i] + extraCandies >= max) {
              result.add(true);
            } else {
                result.add(false);
            }
        }

        return result;
    }
}
