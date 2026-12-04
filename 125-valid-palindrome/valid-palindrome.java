class Solution {
    public boolean isPalindrome(String s) {
        int left = 0;
        int right = s.length() -1;
        String ls = s.toLowerCase();
        while(left < right){
            if(!Character.isLetterOrDigit(ls.charAt(left))){
                left++;
            } else if(!Character.isLetterOrDigit(ls.charAt(right))){
                right--;
            } else if(ls.charAt(left) != ls.charAt(right)){
                return false;
            } else{
                left++;
                right--;
            }
        }
        return true;
    }
}