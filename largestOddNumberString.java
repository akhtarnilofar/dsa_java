public class largestOddNumberString {
    public static void main(String[] args) {
        String num = "3456870924";
        int n = num.length();
        for (int i = n -1; i >= 0  ; i--) {
            if(num.charAt(i) %2 != 0){
                // System.out.println(num.substring(0, i+1));
                return num.substring(0, i+1);
            }
        }
        // System.out.println(" ");
        return "";
    }
}
