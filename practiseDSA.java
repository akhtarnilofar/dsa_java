public class practiseDSA {
    public static void main(String[] args) {
       int[][] accounts = {{2,8,7},{7,1,3}, {1,9,5}};

        Solution sc = new Solution();
        int result = sc.maximumWealth(accounts);
        System.out.println("The Maximum wealth is:"+result);
    }
}

class Solution {
    public int maximumWealth(int[][] accounts) {
      int maxWealth = 0;
      for (int i = 0; i < accounts.length; i++) {
        int wealth = 0;
        for (int j = 0; j < accounts[i].length; j++) {
            wealth += accounts[i][j];
        }
        if(wealth > maxWealth){
            maxWealth = wealth;
        }
      }
      return maxWealth;
    }
}
