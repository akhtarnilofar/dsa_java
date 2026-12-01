public class lowercaseStringdsa {
    public static void main(String[] args) {
        String s ="NEELOFAR";
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char ch = Character.toLowerCase(s.charAt(i));
            sb.append(ch); 
        }
        System.out.println(sb.toString());
    }
}
