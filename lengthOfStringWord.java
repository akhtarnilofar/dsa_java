public class lengthOfStringWord {
    public static void main(String[] args) {
        String s = "Hi my name is Neelofar";
        int length = 0;
        int i = s.length() - 1;
        while (i>= 0 && s.charAt(i) == ' ') {
           i--; 
        }
        while(i >= 0 && s.charAt(i) != ' '){
            length++;
            i--;
        }
        System.out.println(length );
    }
}
