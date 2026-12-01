public class length3SameDigitNoString {
    public static void main(String[] args) {
        String num = "67771888899999";
        char max = ' ';
        for (int i = 2; i < num.length(); i++) {
            char n = num.charAt(i);
            if(n == num.charAt(i-1) && n == num.charAt(i-2)){
                if (n > max) {
                    max = n;
                }
            }
        }
        if(max == ' '){
           System.out.println("");
        }
        System.out.println(new String(new char[]{max , max , max})); 
    }
}


//num[i] == num[i-1] 
//num[i] == num[i-2]
//maxchar = ' '

//second  approach 
// public class length3SameDigitNoString {
//     public static void main(String[] args) {
//         String num = "67771888899999";
//         char max = ' ';

//         for (int i = 2; i < num.length(); i++) {
//             char ch = num.charAt(i);

//             if (ch == num.charAt(i - 1) && ch == num.charAt(i - 2)) {
//                 if (ch > max) max = ch;
//             }
//         }

//         return max == ' ' ? "" : "" + max + max + max;
//     }
// }